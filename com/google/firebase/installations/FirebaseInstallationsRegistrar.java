package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.eo0;
import defpackage.f83;
import defpackage.g68;
import defpackage.gf6;
import defpackage.hf6;
import defpackage.ih5;
import defpackage.ld0;
import defpackage.lh5;
import defpackage.mh5;
import defpackage.oe4;
import defpackage.pjb;
import defpackage.qyc;
import defpackage.t73;
import defpackage.xy6;
import defpackage.yc5;
import defpackage.zx1;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

@Keep
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static mh5 lambda$getComponents$0(f83 f83Var) {
        return new lh5((ih5) f83Var.a(ih5.class), f83Var.c(hf6.class), (ExecutorService) f83Var.f(new pjb(ld0.class, ExecutorService.class)), new qyc((Executor) f83Var.f(new pjb(eo0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<t73> getComponents() {
        g68 g68Var = new g68(mh5.class, new Class[0]);
        g68Var.b = LIBRARY_NAME;
        g68Var.a(oe4.a(ih5.class));
        g68Var.a(new oe4(0, 1, hf6.class));
        g68Var.a(new oe4(new pjb(ld0.class, ExecutorService.class), 1, 0));
        g68Var.a(new oe4(new pjb(eo0.class, Executor.class), 1, 0));
        g68Var.f = new yc5(12);
        t73 t73VarB = g68Var.b();
        gf6 gf6Var = new gf6(0);
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(pjb.a(gf6.class));
        return Arrays.asList(t73VarB, new t73(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 1, new zx1(15, gf6Var), hashSet3), xy6.m(LIBRARY_NAME, "18.0.0"));
    }
}
