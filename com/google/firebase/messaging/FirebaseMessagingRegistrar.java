package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.c1e;
import defpackage.dc4;
import defpackage.f83;
import defpackage.g68;
import defpackage.hr1;
import defpackage.if6;
import defpackage.ih5;
import defpackage.mh5;
import defpackage.nh5;
import defpackage.oe4;
import defpackage.pjb;
import defpackage.pre;
import defpackage.rre;
import defpackage.t73;
import defpackage.x74;
import defpackage.xy6;
import java.util.Arrays;
import java.util.List;

@Keep
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(pjb pjbVar, f83 f83Var) {
        ih5 ih5Var = (ih5) f83Var.a(ih5.class);
        hr1.r(f83Var.a(nh5.class));
        return new FirebaseMessaging(ih5Var, f83Var.c(dc4.class), f83Var.c(if6.class), (mh5) f83Var.a(mh5.class), f83Var.e(pjbVar), (c1e) f83Var.a(c1e.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<t73> getComponents() {
        pjb pjbVar = new pjb(pre.class, rre.class);
        g68 g68Var = new g68(FirebaseMessaging.class, new Class[0]);
        g68Var.b = LIBRARY_NAME;
        g68Var.a(oe4.a(ih5.class));
        g68Var.a(new oe4(0, 0, nh5.class));
        g68Var.a(new oe4(0, 1, dc4.class));
        g68Var.a(new oe4(0, 1, if6.class));
        g68Var.a(oe4.a(mh5.class));
        g68Var.a(new oe4(pjbVar, 0, 1));
        g68Var.a(oe4.a(c1e.class));
        g68Var.f = new x74(pjbVar, 1);
        if (!(g68Var.d == 0)) {
            throw new IllegalStateException("Instantiation type has already been set.");
        }
        g68Var.d = 1;
        return Arrays.asList(g68Var.b(), xy6.m(LIBRARY_NAME, "24.0.1"));
    }
}
