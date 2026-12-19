package com.facebook.react.bridge;

import com.facebook.debug.holder.PrinterHolder;
import com.facebook.debug.tags.ReactDebugOverlayTags;
import com.facebook.infer.annotation.Assertions;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.systrace.SystraceMessage;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
public class ModuleHolder {
    private static final AtomicInteger sInstanceKeyCounter = new AtomicInteger(1);
    private final boolean mCanOverrideExistingModule;
    private final boolean mHasConstants;

    @GuardedBy("this")
    private boolean mInitializable;
    private final int mInstanceKey;

    @GuardedBy("this")
    private boolean mIsCreating;

    @GuardedBy("this")
    private boolean mIsInitializing;

    @GuardedBy("this")
    @Nullable
    private NativeModule mModule;
    private final String mName;

    @Nullable
    private Provider<? extends NativeModule> mProvider;

    public ModuleHolder(ReactModuleInfo moduleInfo, Provider<? extends NativeModule> provider) {
        this.mInstanceKey = sInstanceKeyCounter.getAndIncrement();
        this.mName = moduleInfo.name();
        this.mCanOverrideExistingModule = moduleInfo.canOverrideExistingModule();
        this.mHasConstants = moduleInfo.hasConstants();
        this.mProvider = provider;
        if (moduleInfo.needsEagerInit()) {
            this.mModule = create();
        }
    }

    public ModuleHolder(NativeModule nativeModule) {
        this.mInstanceKey = sInstanceKeyCounter.getAndIncrement();
        this.mName = nativeModule.getName();
        this.mCanOverrideExistingModule = nativeModule.canOverrideExistingModule();
        this.mHasConstants = true;
        this.mModule = nativeModule;
        PrinterHolder.getPrinter().logMessage(ReactDebugOverlayTags.NATIVE_MODULE, "NativeModule init: %s", this.mName);
    }

    void markInitializable() {
        boolean shouldInitializeNow = false;
        NativeModule module = null;
        synchronized (this) {
            this.mInitializable = true;
            if (this.mModule != null) {
                Assertions.assertCondition(this.mIsInitializing ? false : true);
                shouldInitializeNow = true;
                module = this.mModule;
            }
        }
        if (shouldInitializeNow) {
            doInitialize(module);
        }
    }

    synchronized boolean hasInstance() {
        return this.mModule != null;
    }

    public synchronized void destroy() {
        if (this.mModule != null) {
            this.mModule.onCatalystInstanceDestroy();
        }
    }

    @DoNotStrip
    public String getName() {
        return this.mName;
    }

    public boolean getCanOverrideExistingModule() {
        return this.mCanOverrideExistingModule;
    }

    public boolean getHasConstants() {
        return this.mHasConstants;
    }

    @DoNotStrip
    public NativeModule getModule() {
        NativeModule nativeModule;
        boolean shouldCreate = false;
        synchronized (this) {
            if (this.mModule != null) {
                return this.mModule;
            }
            if (!this.mIsCreating) {
                shouldCreate = true;
                this.mIsCreating = true;
            }
            if (shouldCreate) {
                NativeModule nativeModuleCreate = create();
                synchronized (this) {
                    this.mIsCreating = false;
                    notifyAll();
                }
                return nativeModuleCreate;
            }
            synchronized (this) {
                while (this.mModule == null && this.mIsCreating) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                    }
                }
                nativeModule = (NativeModule) Assertions.assertNotNull(this.mModule);
            }
            return nativeModule;
        }
    }

    private NativeModule create() {
        SoftAssertions.assertCondition(this.mModule == null, "Creating an already created module.");
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_START, this.mName, this.mInstanceKey);
        SystraceMessage.beginSection(0L, "ModuleHolder.createModule").arg("name", this.mName).flush();
        PrinterHolder.getPrinter().logMessage(ReactDebugOverlayTags.NATIVE_MODULE, "NativeModule init: %s", this.mName);
        try {
            NativeModule module = (NativeModule) ((Provider) Assertions.assertNotNull(this.mProvider)).get();
            this.mProvider = null;
            boolean shouldInitializeNow = false;
            synchronized (this) {
                this.mModule = module;
                if (this.mInitializable && !this.mIsInitializing) {
                    shouldInitializeNow = true;
                }
            }
            if (shouldInitializeNow) {
                doInitialize(module);
            }
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_END, this.mInstanceKey);
            SystraceMessage.endSection(0L).flush();
            return module;
        } catch (Throwable th) {
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_END, this.mInstanceKey);
            SystraceMessage.endSection(0L).flush();
            throw th;
        }
    }

    private void doInitialize(NativeModule module) {
        SystraceMessage.beginSection(0L, "ModuleHolder.initialize").arg("name", this.mName).flush();
        ReactMarker.logMarker(ReactMarkerConstants.INITIALIZE_MODULE_START, this.mName, this.mInstanceKey);
        boolean shouldInitialize = false;
        try {
            synchronized (this) {
                if (this.mInitializable && !this.mIsInitializing) {
                    shouldInitialize = true;
                    this.mIsInitializing = true;
                }
            }
            if (shouldInitialize) {
                module.initialize();
                synchronized (this) {
                    this.mIsInitializing = false;
                }
            }
            ReactMarker.logMarker(ReactMarkerConstants.INITIALIZE_MODULE_END, this.mInstanceKey);
            SystraceMessage.endSection(0L).flush();
        } catch (Throwable th) {
            ReactMarker.logMarker(ReactMarkerConstants.INITIALIZE_MODULE_END, this.mInstanceKey);
            SystraceMessage.endSection(0L).flush();
            throw th;
        }
    }
}
