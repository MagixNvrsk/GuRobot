package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import android.util.Log;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class UnpackingSoSource extends DirectorySoSource {
    private static final String DEPS_FILE_NAME = "dso_deps";
    private static final String LOCK_FILE_NAME = "dso_lock";
    private static final String MANIFEST_FILE_NAME = "dso_manifest";
    private static final byte MANIFEST_VERSION = 1;
    private static final byte STATE_CLEAN = 1;
    private static final byte STATE_DIRTY = 0;
    private static final String STATE_FILE_NAME = "dso_state";
    private static final String TAG = "fb-UnpackingSoSource";

    @Nullable
    private String[] mAbis;
    protected final Context mContext;

    protected abstract Unpacker makeUnpacker() throws IOException;

    protected UnpackingSoSource(Context context, String name) {
        super(getSoStorePath(context, name), 1);
        this.mContext = context;
    }

    protected UnpackingSoSource(Context context, File storePath) {
        super(storePath, 1);
        this.mContext = context;
    }

    public static File getSoStorePath(Context context, String name) {
        return new File(context.getApplicationInfo().dataDir + "/" + name);
    }

    @Override // com.facebook.soloader.SoSource
    public String[] getSoSourceAbis() {
        return this.mAbis == null ? super.getSoSourceAbis() : this.mAbis;
    }

    public void setSoSourceAbis(String[] abis) {
        this.mAbis = abis;
    }

    public static class Dso {
        public final String hash;
        public final String name;

        public Dso(String name, String hash) {
            this.name = name;
            this.hash = hash;
        }
    }

    public static final class DsoManifest {
        public final Dso[] dsos;

        public DsoManifest(Dso[] dsos) {
            this.dsos = dsos;
        }

        static final DsoManifest read(DataInput xdi) throws IOException {
            int version = xdi.readByte();
            if (version != 1) {
                throw new RuntimeException("wrong dso manifest version");
            }
            int nrDso = xdi.readInt();
            if (nrDso < 0) {
                throw new RuntimeException("illegal number of shared libraries");
            }
            Dso[] dsos = new Dso[nrDso];
            for (int i = 0; i < nrDso; i++) {
                dsos[i] = new Dso(xdi.readUTF(), xdi.readUTF());
            }
            return new DsoManifest(dsos);
        }

        public final void write(DataOutput xdo) throws IOException {
            xdo.writeByte(1);
            xdo.writeInt(this.dsos.length);
            for (int i = 0; i < this.dsos.length; i++) {
                xdo.writeUTF(this.dsos[i].name);
                xdo.writeUTF(this.dsos[i].hash);
            }
        }
    }

    protected static final class InputDso implements Closeable {
        public final InputStream content;
        public final Dso dso;

        public InputDso(Dso dso, InputStream content) {
            this.dso = dso;
            this.content = content;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.content.close();
        }
    }

    protected static abstract class InputDsoIterator implements Closeable {
        public abstract boolean hasNext();

        public abstract InputDso next() throws IOException;

        protected InputDsoIterator() {
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }

    protected static abstract class Unpacker implements Closeable {
        protected abstract DsoManifest getDsoManifest() throws IOException;

        protected abstract InputDsoIterator openDsoIterator() throws IOException;

        protected Unpacker() {
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    /* JADX WARN: Code duplicated, block: B:26:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void writeState(File stateFileName, byte state) throws Throwable {
        RandomAccessFile stateFile = new RandomAccessFile(stateFileName, "rw");
        Throwable th = null;
        try {
            stateFile.seek(0L);
            stateFile.write(state);
            stateFile.setLength(stateFile.getFilePointer());
            stateFile.getFD().sync();
            if (stateFile != null) {
                if (0 != 0) {
                    try {
                        stateFile.close();
                        return;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        return;
                    }
                }
                stateFile.close();
            }
        } catch (Throwable th3) {
            th = th3;
            if (stateFile != null) {
                if (th != null) {
                    stateFile.close();
                } else {
                    stateFile.close();
                }
            }
            throw th;
        }
    }

    private void deleteUnmentionedFiles(Dso[] dsos) throws IOException {
        String[] existingFiles = this.soDirectory.list();
        if (existingFiles == null) {
            throw new IOException("unable to list directory " + this.soDirectory);
        }
        for (String fileName : existingFiles) {
            if (!fileName.equals(STATE_FILE_NAME) && !fileName.equals(LOCK_FILE_NAME) && !fileName.equals(DEPS_FILE_NAME) && !fileName.equals(MANIFEST_FILE_NAME)) {
                boolean found = false;
                for (int j = 0; !found && j < dsos.length; j++) {
                    if (dsos[j].name.equals(fileName)) {
                        found = true;
                    }
                }
                if (!found) {
                    File fileNameToDelete = new File(this.soDirectory, fileName);
                    Log.v(TAG, "deleting unaccounted-for file " + fileNameToDelete);
                    SysUtil.dumbDeleteRecursive(fileNameToDelete);
                }
            }
        }
    }

    private void extractDso(InputDso iDso, byte[] ioBuffer) throws IOException {
        RandomAccessFile dsoFile;
        Log.i(TAG, "extracting DSO " + iDso.dso.name);
        if (!this.soDirectory.setWritable(true, true)) {
            throw new IOException("cannot make directory writable for us: " + this.soDirectory);
        }
        File dsoFileName = new File(this.soDirectory, iDso.dso.name);
        try {
            dsoFile = new RandomAccessFile(dsoFileName, "rw");
        } catch (IOException ex) {
            Log.w(TAG, "error overwriting " + dsoFileName + " trying to delete and start over", ex);
            SysUtil.dumbDeleteRecursive(dsoFileName);
            dsoFile = new RandomAccessFile(dsoFileName, "rw");
        }
        try {
            InputStream dsoContent = iDso.content;
            int sizeHint = dsoContent.available();
            if (sizeHint > 1) {
                SysUtil.fallocateIfSupported(dsoFile.getFD(), sizeHint);
            }
            SysUtil.copyBytes(dsoFile, iDso.content, Integer.MAX_VALUE, ioBuffer);
            dsoFile.setLength(dsoFile.getFilePointer());
            if (!dsoFileName.setExecutable(true, false)) {
                throw new IOException("cannot make file executable: " + dsoFileName);
            }
            dsoFile.close();
        } catch (Throwable th) {
            dsoFile.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0094 A[EDGE_INSN: B:102:0x0094->B:25:0x0094 BREAK  A[LOOP:1: B:13:0x005f->B:21:0x0087], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:11:0x0058 A[Catch: Throwable -> 0x00a6, all -> 0x00b8, TRY_LEAVE, TryCatch #7 {all -> 0x00b8, blocks: (B:4:0x0037, B:7:0x003e, B:8:0x0046, B:9:0x0052, B:11:0x0058, B:29:0x009d, B:42:0x00b4, B:32:0x00a2, B:52:0x00c5, B:56:0x00ce, B:55:0x00ca, B:53:0x00c8, B:23:0x008b), top: B:80:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0066 A[Catch: Throwable -> 0x00bb, all -> 0x010f, TryCatch #12 {Throwable -> 0x00bb, all -> 0x010f, blocks: (B:14:0x0061, B:16:0x0066, B:18:0x0076, B:26:0x0096), top: B:91:0x0061 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0096 A[Catch: Throwable -> 0x00bb, all -> 0x010f, TRY_ENTER, TRY_LEAVE, TryCatch #12 {Throwable -> 0x00bb, all -> 0x010f, blocks: (B:14:0x0061, B:16:0x0066, B:18:0x0076, B:26:0x0096), top: B:91:0x0061 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ce A[Catch: Throwable -> 0x00a6, all -> 0x00b8, TRY_LEAVE, TryCatch #7 {all -> 0x00b8, blocks: (B:4:0x0037, B:7:0x003e, B:8:0x0046, B:9:0x0052, B:11:0x0058, B:29:0x009d, B:42:0x00b4, B:32:0x00a2, B:52:0x00c5, B:56:0x00ce, B:55:0x00ca, B:53:0x00c8, B:23:0x008b), top: B:80:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0052 A[SYNTHETIC] */
    private void regenerate(byte state, DsoManifest desiredManifest, InputDsoIterator dsoIterator) throws Throwable {
        DsoManifest existingManifest;
        Throwable th;
        Throwable th2;
        DsoManifest existingManifest2;
        byte[] ioBuffer;
        InputDso iDso;
        boolean obsolete;
        int i;
        Log.v(TAG, "regenerating DSO store " + getClass().getName());
        File manifestFileName = new File(this.soDirectory, MANIFEST_FILE_NAME);
        RandomAccessFile manifestFile = new RandomAccessFile(manifestFileName, "rw");
        Throwable th3 = null;
        if (state != 1) {
            existingManifest = null;
            if (existingManifest == null) {
                existingManifest2 = new DsoManifest(new Dso[0]);
            } else {
                existingManifest2 = existingManifest;
            }
            deleteUnmentionedFiles(desiredManifest.dsos);
            ioBuffer = new byte[32768];
            while (dsoIterator.hasNext()) {
                iDso = dsoIterator.next();
                Throwable th4 = null;
                obsolete = true;
                i = 0;
                while (obsolete) {
                    if (i < existingManifest2.dsos.length) {
                        break;
                        break;
                    } else {
                        if (!existingManifest2.dsos[i].name.equals(iDso.dso.name)) {
                        }
                        i++;
                    }
                }
                if (obsolete) {
                    extractDso(iDso, ioBuffer);
                }
                if (iDso == null) {
                    if (0 != 0) {
                        iDso.close();
                    } else {
                        iDso.close();
                    }
                }
            }
            if (manifestFile != null) {
                if (0 != 0) {
                    manifestFile.close();
                } else {
                    manifestFile.close();
                }
            }
            Log.v(TAG, "Finished regenerating DSO store " + getClass().getName());
            return;
        }
        try {
            try {
                DsoManifest existingManifest3 = DsoManifest.read(manifestFile);
                existingManifest = existingManifest3;
            } catch (Exception ex) {
                Log.i(TAG, "error reading existing DSO manifest", ex);
                existingManifest = null;
            }
            if (existingManifest == null) {
                try {
                    existingManifest2 = new DsoManifest(new Dso[0]);
                } catch (Throwable th5) {
                    Throwable th6 = th5;
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        th = th6;
                        th2 = th7;
                    }
                }
            } else {
                existingManifest2 = existingManifest;
            }
            deleteUnmentionedFiles(desiredManifest.dsos);
            ioBuffer = new byte[32768];
            while (dsoIterator.hasNext()) {
                iDso = dsoIterator.next();
                Throwable th8 = null;
                obsolete = true;
                i = 0;
                while (obsolete) {
                    try {
                        if (i < existingManifest2.dsos.length) {
                            break;
                        }
                        if (!existingManifest2.dsos[i].name.equals(iDso.dso.name) && existingManifest2.dsos[i].hash.equals(iDso.dso.hash)) {
                            obsolete = false;
                        }
                        i++;
                    } catch (Throwable th9) {
                        th = th9;
                        if (iDso != null) {
                            if (th8 != null) {
                                iDso.close();
                            } else {
                                iDso.close();
                            }
                        }
                        throw th;
                    }
                }
                if (obsolete) {
                    extractDso(iDso, ioBuffer);
                }
                if (iDso == null) {
                    if (0 != 0) {
                        try {
                            iDso.close();
                        } catch (Throwable th10) {
                            th8.addSuppressed(th10);
                        }
                    } else {
                        iDso.close();
                    }
                }
            }
            if (manifestFile != null) {
                if (0 != 0) {
                    try {
                        manifestFile.close();
                    } catch (Throwable th11) {
                        th3.addSuppressed(th11);
                    }
                } else {
                    manifestFile.close();
                }
            }
            Log.v(TAG, "Finished regenerating DSO store " + getClass().getName());
            return;
        } catch (Throwable th12) {
            th2 = th12;
            th = null;
        }
        if (manifestFile == null) {
            throw th2;
        }
        if (th == null) {
            manifestFile.close();
            throw th2;
        }
        try {
            manifestFile.close();
            throw th2;
        } catch (Throwable th13) {
            th.addSuppressed(th13);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x00f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:? A[Catch: Throwable -> 0x00fd, all -> 0x012f, SYNTHETIC, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Throwable -> 0x00fd, blocks: (B:11:0x0061, B:13:0x0071, B:14:0x0079, B:16:0x0081, B:18:0x008b, B:89:0x0133, B:86:0x012b, B:92:0x013c, B:91:0x0138, B:61:0x00fc), top: B:107:0x0061 }] */
    /* JADX WARN: Code duplicated, block: B:139:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x013c A[Catch: Throwable -> 0x00fd, all -> 0x012f, TRY_LEAVE, TryCatch #0 {Throwable -> 0x00fd, blocks: (B:11:0x0061, B:13:0x0071, B:14:0x0079, B:16:0x0081, B:18:0x008b, B:89:0x0133, B:86:0x012b, B:92:0x013c, B:91:0x0138, B:61:0x00fc), top: B:107:0x0061 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0152  */
    private boolean refreshLocked(final FileLocker lock, int flags, final byte[] deps) throws Throwable {
        byte state;
        Throwable th;
        Throwable th2;
        Throwable th3;
        final File stateFileName = new File(this.soDirectory, STATE_FILE_NAME);
        RandomAccessFile stateFile = new RandomAccessFile(stateFileName, "rw");
        Throwable th4 = null;
        try {
            state = stateFile.readByte();
            if (state != 1) {
                Log.v(TAG, "dso store " + this.soDirectory + " regeneration interrupted: wiping clean");
                state = STATE_DIRTY;
            }
        } catch (EOFException e) {
            state = STATE_DIRTY;
        } catch (Throwable th5) {
            th = th5;
            if (stateFile != null) {
                if (th4 != null) {
                    stateFile.close();
                } else {
                    stateFile.close();
                }
            }
            throw th;
        }
        if (stateFile != null) {
            if (0 != 0) {
                try {
                    stateFile.close();
                } catch (Throwable th6) {
                    th4.addSuppressed(th6);
                }
            } else {
                stateFile.close();
            }
        }
        final File depsFileName = new File(this.soDirectory, DEPS_FILE_NAME);
        DsoManifest desiredManifest = null;
        RandomAccessFile depsFile = new RandomAccessFile(depsFileName, "rw");
        Throwable th7 = null;
        try {
            try {
                byte[] existingDeps = new byte[(int) depsFile.length()];
                if (depsFile.read(existingDeps) != existingDeps.length) {
                    Log.v(TAG, "short read of so store deps file: marking unclean");
                    state = STATE_DIRTY;
                }
                if (!Arrays.equals(existingDeps, deps)) {
                    Log.v(TAG, "deps mismatch on deps store: regenerating");
                    state = STATE_DIRTY;
                }
                if (state == 0) {
                    Log.v(TAG, "so store dirty: regenerating");
                    writeState(stateFileName, STATE_DIRTY);
                    Unpacker u = makeUnpacker();
                    Throwable th8 = null;
                    try {
                        try {
                            desiredManifest = u.getDsoManifest();
                            InputDsoIterator idi = u.openDsoIterator();
                            Throwable th9 = null;
                            try {
                                regenerate(state, desiredManifest, idi);
                                if (idi != null) {
                                    if (0 != 0) {
                                        try {
                                            idi.close();
                                        } catch (Throwable th10) {
                                            th9.addSuppressed(th10);
                                        }
                                    } else {
                                        idi.close();
                                    }
                                }
                                if (u != null) {
                                    if (0 != 0) {
                                        try {
                                            u.close();
                                        } catch (Throwable th11) {
                                            th8.addSuppressed(th11);
                                        }
                                    } else {
                                        u.close();
                                    }
                                }
                            } catch (Throwable th12) {
                                if (idi != null) {
                                    if (0 != 0) {
                                        try {
                                            idi.close();
                                        } catch (Throwable th13) {
                                            th9.addSuppressed(th13);
                                        }
                                    } else {
                                        idi.close();
                                    }
                                }
                                throw th12;
                            }
                        } catch (Throwable th14) {
                            th3 = th14;
                            th2 = null;
                            if (u != null) {
                                throw th3;
                            }
                            if (th2 == null) {
                                u.close();
                                throw th3;
                            }
                            try {
                                u.close();
                                throw th3;
                            } catch (Throwable th15) {
                                th2.addSuppressed(th15);
                                throw th3;
                            }
                        }
                    } catch (Throwable th16) {
                        try {
                            throw th16;
                        } catch (Throwable th17) {
                            th2 = th16;
                            th3 = th17;
                            if (u != null) {
                                throw th3;
                            }
                            if (th2 == null) {
                                u.close();
                                throw th3;
                            }
                            u.close();
                            throw th3;
                        }
                    }
                }
                if (depsFile != null) {
                    if (0 != 0) {
                        try {
                            depsFile.close();
                        } catch (Throwable th18) {
                            th7.addSuppressed(th18);
                        }
                    } else {
                        depsFile.close();
                    }
                }
                if (desiredManifest == null) {
                    return false;
                }
                final DsoManifest manifest = desiredManifest;
                Runnable syncer = new Runnable() { // from class: com.facebook.soloader.UnpackingSoSource.1
                    /* JADX WARN: Code duplicated, block: B:34:0x00bb A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:39:0x00c6 A[Catch: all -> 0x007e, TryCatch #11 {all -> 0x007e, blocks: (B:3:0x0001, B:8:0x0022, B:27:0x00ae, B:19:0x007a, B:9:0x0025, B:14:0x0041, B:42:0x00d0, B:41:0x00cb, B:15:0x0044, B:50:0x00df, B:54:0x00e8, B:53:0x00e4, B:51:0x00e2, B:35:0x00bd, B:39:0x00c6, B:38:0x00c2, B:36:0x00c0), top: B:62:0x0001, outer: #1, inners: #0, #3, #5, #9 }] */
                    /* JADX WARN: Code duplicated, block: B:49:0x00dd A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:54:0x00e8 A[Catch: all -> 0x007e, TRY_LEAVE, TryCatch #11 {all -> 0x007e, blocks: (B:3:0x0001, B:8:0x0022, B:27:0x00ae, B:19:0x007a, B:9:0x0025, B:14:0x0041, B:42:0x00d0, B:41:0x00cb, B:15:0x0044, B:50:0x00df, B:54:0x00e8, B:53:0x00e4, B:51:0x00e2, B:35:0x00bd, B:39:0x00c6, B:38:0x00c2, B:36:0x00c0), top: B:62:0x0001, outer: #1, inners: #0, #3, #5, #9 }] */
                    /* JADX WARN: Code duplicated, block: B:65:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:69:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    public void run() {
                        Throwable th19 = null;
                        try {
                            try {
                                Log.v(UnpackingSoSource.TAG, "starting syncer worker");
                                RandomAccessFile depsFile2 = new RandomAccessFile(depsFileName, "rw");
                                Throwable th20 = null;
                                try {
                                    depsFile2.write(deps);
                                    depsFile2.setLength(depsFile2.getFilePointer());
                                    if (depsFile2 != null) {
                                        if (0 != 0) {
                                            try {
                                                depsFile2.close();
                                            } catch (Throwable th21) {
                                                th20.addSuppressed(th21);
                                            }
                                        } else {
                                            depsFile2.close();
                                        }
                                    }
                                    File manifestFileName = new File(UnpackingSoSource.this.soDirectory, UnpackingSoSource.MANIFEST_FILE_NAME);
                                    RandomAccessFile manifestFile = new RandomAccessFile(manifestFileName, "rw");
                                    Throwable th22 = null;
                                    try {
                                        manifest.write(manifestFile);
                                        if (manifestFile != null) {
                                            if (0 != 0) {
                                                try {
                                                    manifestFile.close();
                                                } catch (Throwable th23) {
                                                    th22.addSuppressed(th23);
                                                }
                                            } else {
                                                manifestFile.close();
                                            }
                                        }
                                        SysUtil.fsyncRecursive(UnpackingSoSource.this.soDirectory);
                                        UnpackingSoSource.writeState(stateFileName, (byte) 1);
                                        Log.v(UnpackingSoSource.TAG, "releasing dso store lock for " + UnpackingSoSource.this.soDirectory + " (from syncer thread)");
                                        lock.close();
                                    } catch (Throwable th24) {
                                        th = th24;
                                        if (manifestFile != null) {
                                            if (th19 != null) {
                                                manifestFile.close();
                                            } else {
                                                manifestFile.close();
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th25) {
                                    th = th25;
                                    if (depsFile2 != null) {
                                        if (th19 != null) {
                                            depsFile2.close();
                                        } else {
                                            depsFile2.close();
                                        }
                                    }
                                    throw th;
                                }
                            } catch (IOException ex) {
                                throw new RuntimeException(ex);
                            }
                        } catch (Throwable th26) {
                            Log.v(UnpackingSoSource.TAG, "releasing dso store lock for " + UnpackingSoSource.this.soDirectory + " (from syncer thread)");
                            lock.close();
                            throw th26;
                        }
                    }
                };
                if ((flags & 1) != 0) {
                    new Thread(syncer, "SoSync:" + this.soDirectory.getName()).start();
                } else {
                    syncer.run();
                }
                return true;
            } catch (Throwable th19) {
                try {
                    throw th19;
                } catch (Throwable th20) {
                    th = th19;
                    th = th20;
                    if (depsFile != null) {
                        throw th;
                    }
                    if (th == null) {
                        depsFile.close();
                        throw th;
                    }
                    try {
                        depsFile.close();
                        throw th;
                    } catch (Throwable th21) {
                        th.addSuppressed(th21);
                        throw th;
                    }
                }
            }
        } catch (Throwable th22) {
            th = th22;
            th = null;
            if (depsFile != null) {
                throw th;
            }
            if (th == null) {
                depsFile.close();
                throw th;
            }
            depsFile.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    protected byte[] getDepsBlock() throws Throwable {
        Throwable th;
        Parcel parcel = Parcel.obtain();
        Unpacker u = makeUnpacker();
        Throwable th2 = null;
        try {
            Dso[] dsos = u.getDsoManifest().dsos;
            parcel.writeByte((byte) 1);
            parcel.writeInt(dsos.length);
            for (int i = 0; i < dsos.length; i++) {
                parcel.writeString(dsos[i].name);
                parcel.writeString(dsos[i].hash);
            }
            if (u != null) {
                if (0 != 0) {
                    try {
                        u.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                } else {
                    u.close();
                }
            }
            byte[] depsBlock = parcel.marshall();
            parcel.recycle();
            return depsBlock;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                th2 = th4;
                th = th5;
                if (u != null) {
                    if (th2 != null) {
                        u.close();
                    } else {
                        u.close();
                    }
                }
                throw th;
            }
        }
    }

    @Override // com.facebook.soloader.SoSource
    protected void prepare(int flags) throws IOException {
        SysUtil.mkdirOrThrow(this.soDirectory);
        File lockFileName = new File(this.soDirectory, LOCK_FILE_NAME);
        FileLocker lock = FileLocker.lock(lockFileName);
        try {
            Log.v(TAG, "locked dso store " + this.soDirectory);
            if (refreshLocked(lock, flags, getDepsBlock())) {
                lock = null;
            } else {
                Log.i(TAG, "dso store is up-to-date: " + this.soDirectory);
            }
        } finally {
            if (lock != null) {
                Log.v(TAG, "releasing dso store lock for " + this.soDirectory);
                lock.close();
            } else {
                Log.v(TAG, "not releasing dso store lock for " + this.soDirectory + " (syncer thread started)");
            }
        }
    }
}
