package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.are;
import defpackage.f83;
import defpackage.g68;
import defpackage.n06;
import defpackage.oe4;
import defpackage.pjb;
import defpackage.pre;
import defpackage.rre;
import defpackage.t73;
import defpackage.tre;
import defpackage.xy6;
import defpackage.ya7;
import defpackage.zu0;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

@Keep
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ rre lambda$getComponents$0(f83 f83Var) {
        tre.b((Context) f83Var.a(Context.class));
        return tre.a().c(zu0.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ rre lambda$getComponents$1(f83 f83Var) {
        tre.b((Context) f83Var.a(Context.class));
        return tre.a().c(zu0.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ rre lambda$getComponents$2(f83 f83Var) {
        tre.b((Context) f83Var.a(Context.class));
        return tre.a().c(zu0.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<t73> getComponents() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(pjb.a(rre.class));
        for (Class cls : new Class[0]) {
            n06.j(cls, "Null interface");
            hashSet.add(pjb.a(cls));
        }
        oe4 oe4VarA = oe4.a(Context.class);
        if (!(!hashSet.contains(oe4VarA.a))) {
            throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
        }
        hashSet2.add(oe4VarA);
        t73 t73Var = new t73(LIBRARY_NAME, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new are(2), hashSet3);
        g68 g68VarA = t73.a(new pjb(ya7.class, rre.class));
        g68VarA.a(oe4.a(Context.class));
        g68VarA.f = new are(3);
        t73 t73VarB = g68VarA.b();
        g68 g68VarA2 = t73.a(new pjb(pre.class, rre.class));
        g68VarA2.a(oe4.a(Context.class));
        g68VarA2.f = new are(4);
        return Arrays.asList(t73Var, t73VarB, g68VarA2.b(), xy6.m(LIBRARY_NAME, "18.2.0"));
    }
}
