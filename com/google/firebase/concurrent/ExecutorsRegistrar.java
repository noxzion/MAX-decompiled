package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.ae4;
import defpackage.eo0;
import defpackage.f83;
import defpackage.g68;
import defpackage.i74;
import defpackage.j83;
import defpackage.ld0;
import defpackage.n06;
import defpackage.pjb;
import defpackage.qx3;
import defpackage.t73;
import defpackage.tc7;
import defpackage.v97;
import defpackage.xte;
import defpackage.zte;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

@SuppressLint({"ThreadPoolCreation"})
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    static final v97 BG_EXECUTOR = new v97(new j83(1));
    static final v97 LITE_EXECUTOR = new v97(new j83(2));
    static final v97 BLOCKING_EXECUTOR = new v97(new j83(3));
    static final v97 SCHEDULER = new v97(new j83(4));

    private static StrictMode.ThreadPolicy bgPolicy() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        builderDetectNetwork.detectResourceMismatches();
        builderDetectNetwork.detectUnbufferedIo();
        return builderDetectNetwork.penaltyLog().build();
    }

    private static ThreadFactory factory(String str, int i) {
        return new qx3(str, i, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService lambda$getComponents$4(f83 f83Var) {
        return (ScheduledExecutorService) BG_EXECUTOR.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService lambda$getComponents$5(f83 f83Var) {
        return (ScheduledExecutorService) BLOCKING_EXECUTOR.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService lambda$getComponents$6(f83 f83Var) {
        return (ScheduledExecutorService) LITE_EXECUTOR.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Executor lambda$getComponents$7(f83 f83Var) {
        return xte.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService lambda$static$0() {
        return scheduled(Executors.newFixedThreadPool(4, factory("Firebase Background", 10, bgPolicy())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService lambda$static$1() {
        return scheduled(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), factory("Firebase Lite", 0, litePolicy())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService lambda$static$2() {
        return scheduled(Executors.newCachedThreadPool(factory("Firebase Blocking", 11)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService lambda$static$3() {
        return Executors.newSingleThreadScheduledExecutor(factory("Firebase Scheduler", 0));
    }

    private static StrictMode.ThreadPolicy litePolicy() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    private static ScheduledExecutorService scheduled(ExecutorService executorService) {
        return new ae4(executorService, (ScheduledExecutorService) SCHEDULER.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<t73> getComponents() {
        pjb pjbVar = new pjb(ld0.class, ScheduledExecutorService.class);
        pjb[] pjbVarArr = {new pjb(ld0.class, ExecutorService.class), new pjb(ld0.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(pjbVar);
        for (pjb pjbVar2 : pjbVarArr) {
            n06.j(pjbVar2, "Null interface");
        }
        Collections.addAll(hashSet, pjbVarArr);
        t73 t73Var = new t73(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new i74(12), hashSet3);
        pjb pjbVar3 = new pjb(eo0.class, ScheduledExecutorService.class);
        pjb[] pjbVarArr2 = {new pjb(eo0.class, ExecutorService.class), new pjb(eo0.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(pjbVar3);
        for (pjb pjbVar4 : pjbVarArr2) {
            n06.j(pjbVar4, "Null interface");
        }
        Collections.addAll(hashSet4, pjbVarArr2);
        t73 t73Var2 = new t73(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new i74(13), hashSet6);
        pjb pjbVar5 = new pjb(tc7.class, ScheduledExecutorService.class);
        pjb[] pjbVarArr3 = {new pjb(tc7.class, ExecutorService.class), new pjb(tc7.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(pjbVar5);
        for (pjb pjbVar6 : pjbVarArr3) {
            n06.j(pjbVar6, "Null interface");
        }
        Collections.addAll(hashSet7, pjbVarArr3);
        t73 t73Var3 = new t73(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new i74(14), hashSet9);
        g68 g68VarA = t73.a(new pjb(zte.class, Executor.class));
        g68VarA.f = new i74(15);
        return Arrays.asList(t73Var, t73Var2, t73Var3, g68VarA.b());
    }

    private static ThreadFactory factory(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return new qx3(str, i, threadPolicy);
    }
}
