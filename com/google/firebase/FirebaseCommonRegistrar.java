package com.google.firebase;

import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.dc4;
import defpackage.g68;
import defpackage.gf6;
import defpackage.hf6;
import defpackage.i74;
import defpackage.if6;
import defpackage.ih5;
import defpackage.ld0;
import defpackage.n06;
import defpackage.oe4;
import defpackage.pjb;
import defpackage.t73;
import defpackage.u90;
import defpackage.w87;
import defpackage.x74;
import defpackage.xy6;
import defpackage.yc5;
import defpackage.z74;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(pjb.a(dc4.class));
        for (Class cls : new Class[0]) {
            n06.j(cls, "Null interface");
            hashSet.add(pjb.a(cls));
        }
        oe4 oe4Var = new oe4(2, 0, u90.class);
        if (!(!hashSet.contains(oe4Var.a))) {
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }
        hashSet2.add(oe4Var);
        arrayList.add(new t73(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new i74(5), hashSet3));
        pjb pjbVar = new pjb(ld0.class, Executor.class);
        g68 g68Var = new g68(z74.class, new Class[]{hf6.class, if6.class});
        g68Var.a(oe4.a(Context.class));
        g68Var.a(oe4.a(ih5.class));
        g68Var.a(new oe4(2, 0, gf6.class));
        g68Var.a(new oe4(1, 1, dc4.class));
        g68Var.a(new oe4(pjbVar, 1, 0));
        g68Var.f = new x74(pjbVar, 0);
        arrayList.add(g68Var.b());
        arrayList.add(xy6.m("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(xy6.m("fire-core", "21.0.0"));
        arrayList.add(xy6.m("device-name", a(Build.PRODUCT)));
        arrayList.add(xy6.m("device-model", a(Build.DEVICE)));
        arrayList.add(xy6.m("device-brand", a(Build.BRAND)));
        arrayList.add(xy6.o("android-target-sdk", new yc5(8)));
        arrayList.add(xy6.o("android-min-sdk", new yc5(9)));
        arrayList.add(xy6.o("android-platform", new yc5(10)));
        arrayList.add(xy6.o("android-installer", new yc5(11)));
        try {
            w87.b.getClass();
            str = "2.0.20";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(xy6.m("kotlin", str));
        }
        return arrayList;
    }
}
