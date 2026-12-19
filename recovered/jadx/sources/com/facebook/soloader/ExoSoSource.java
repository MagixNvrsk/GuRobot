package com.facebook.soloader;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ExoSoSource extends UnpackingSoSource {
    public ExoSoSource(Context context, String name) {
        super(context, name);
    }

    @Override // com.facebook.soloader.UnpackingSoSource
    protected UnpackingSoSource.Unpacker makeUnpacker() throws IOException {
        return new ExoUnpacker(this);
    }

    private final class ExoUnpacker extends UnpackingSoSource.Unpacker {
        private final FileDso[] mDsos;

        /* JADX WARN: Code duplicated, block: B:105:? A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:26:0x00cc A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:34:0x00dd A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:64:0x018a A[Catch: Throwable -> 0x00d2, all -> 0x0177, TRY_LEAVE, TryCatch #5 {all -> 0x0177, blocks: (B:11:0x0079, B:50:0x0158, B:61:0x017c, B:58:0x016f, B:27:0x00ce, B:64:0x018a, B:63:0x0181, B:28:0x00d1), top: B:80:0x0079 }] */
        /* JADX WARN: Code duplicated, block: B:69:0x019a  */
        /* JADX WARN: Code duplicated, block: B:78:0x00ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
        ExoUnpacker(UnpackingSoSource soSource) throws Throwable {
            Throwable th;
            Throwable th2;
            Context context = ExoSoSource.this.mContext;
            File exoDir = new File("/data/local/tmp/exopackage/" + context.getPackageName() + "/native-libs/");
            ArrayList<FileDso> providedLibraries = new ArrayList<>();
            Set<String> librariesAbiSet = new LinkedHashSet<>();
            String[] supportedAbis = SysUtil.getSupportedAbis();
            int length = supportedAbis.length;
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= length) {
                    soSource.setSoSourceAbis((String[]) librariesAbiSet.toArray(new String[librariesAbiSet.size()]));
                    this.mDsos = (FileDso[]) providedLibraries.toArray(new FileDso[providedLibraries.size()]);
                    return;
                }
                String abi = supportedAbis[i2];
                File abiDir = new File(exoDir, abi);
                if (abiDir.isDirectory()) {
                    librariesAbiSet.add(abi);
                    File metadataFileName = new File(abiDir, "metadata.txt");
                    if (metadataFileName.isFile()) {
                        FileReader fr = new FileReader(metadataFileName);
                        Throwable th3 = null;
                        try {
                            try {
                                BufferedReader br = new BufferedReader(fr);
                                Throwable th4 = null;
                                while (true) {
                                    try {
                                        String line = br.readLine();
                                        if (line == null) {
                                            if (br != null) {
                                                if (0 != 0) {
                                                    try {
                                                        br.close();
                                                    } catch (Throwable th5) {
                                                        th4.addSuppressed(th5);
                                                    }
                                                } else {
                                                    br.close();
                                                }
                                            }
                                            if (fr != null) {
                                                if (0 == 0) {
                                                    fr.close();
                                                    break;
                                                }
                                                try {
                                                    fr.close();
                                                    break;
                                                } catch (Throwable th6) {
                                                    th3.addSuppressed(th6);
                                                    break;
                                                }
                                            }
                                            break;
                                        }
                                        if (line.length() != 0) {
                                            int sep = line.indexOf(32);
                                            if (sep == -1) {
                                                throw new RuntimeException("illegal line in exopackage metadata: [" + line + "]");
                                            }
                                            String soName = line.substring(0, sep) + ".so";
                                            int nrAlreadyProvided = providedLibraries.size();
                                            boolean found = false;
                                            for (int i3 = 0; i3 < nrAlreadyProvided; i3++) {
                                                if (providedLibraries.get(i3).name.equals(soName)) {
                                                    found = true;
                                                    break;
                                                }
                                            }
                                            if (!found) {
                                                String backingFileBaseName = line.substring(sep + 1);
                                                providedLibraries.add(new FileDso(soName, backingFileBaseName, new File(abiDir, backingFileBaseName)));
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        if (br != null) {
                                            if (th4 != null) {
                                                br.close();
                                            } else {
                                                br.close();
                                            }
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Throwable th8) {
                                th2 = th8;
                                th = null;
                                if (fr != null) {
                                    throw th2;
                                }
                                if (th == null) {
                                    fr.close();
                                    throw th2;
                                }
                                try {
                                    fr.close();
                                    throw th2;
                                } catch (Throwable th9) {
                                    th.addSuppressed(th9);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th10) {
                            try {
                                throw th10;
                            } catch (Throwable th11) {
                                th = th10;
                                th2 = th11;
                                if (fr != null) {
                                    throw th2;
                                }
                                if (th == null) {
                                    fr.close();
                                    throw th2;
                                }
                                fr.close();
                                throw th2;
                            }
                        }
                    } else {
                        continue;
                    }
                }
                i = i2 + 1;
            }
        }

        @Override // com.facebook.soloader.UnpackingSoSource.Unpacker
        protected UnpackingSoSource.DsoManifest getDsoManifest() throws IOException {
            return new UnpackingSoSource.DsoManifest(this.mDsos);
        }

        @Override // com.facebook.soloader.UnpackingSoSource.Unpacker
        protected UnpackingSoSource.InputDsoIterator openDsoIterator() throws IOException {
            return new FileBackedInputDsoIterator();
        }

        private final class FileBackedInputDsoIterator extends UnpackingSoSource.InputDsoIterator {
            private int mCurrentDso;

            private FileBackedInputDsoIterator() {
            }

            @Override // com.facebook.soloader.UnpackingSoSource.InputDsoIterator
            public boolean hasNext() {
                return this.mCurrentDso < ExoUnpacker.this.mDsos.length;
            }

            @Override // com.facebook.soloader.UnpackingSoSource.InputDsoIterator
            public UnpackingSoSource.InputDso next() throws IOException {
                FileDso[] fileDsoArr = ExoUnpacker.this.mDsos;
                int i = this.mCurrentDso;
                this.mCurrentDso = i + 1;
                FileDso fileDso = fileDsoArr[i];
                FileInputStream dsoFile = new FileInputStream(fileDso.backingFile);
                try {
                    UnpackingSoSource.InputDso ret = new UnpackingSoSource.InputDso(fileDso, dsoFile);
                    dsoFile = null;
                    return ret;
                } finally {
                    if (dsoFile != null) {
                        dsoFile.close();
                    }
                }
            }
        }
    }

    private static final class FileDso extends UnpackingSoSource.Dso {
        final File backingFile;

        FileDso(String name, String hash, File backingFile) {
            super(name, hash);
            this.backingFile = backingFile;
        }
    }
}
