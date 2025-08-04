package com.google.firebase.ktx;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.eo0;
import defpackage.g68;
import defpackage.gf6;
import defpackage.ju3;
import defpackage.ld0;
import defpackage.lu7;
import defpackage.oe4;
import defpackage.om3;
import defpackage.p23;
import defpackage.pjb;
import defpackage.qr4;
import defpackage.t73;
import defpackage.tc7;
import defpackage.zte;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;

@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/ktx/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lt73;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<t73> getComponents() {
        g68 g68VarA = t73.a(new pjb(ld0.class, ju3.class));
        g68VarA.a(new oe4(new pjb(ld0.class, Executor.class), 1, 0));
        g68VarA.f = om3.c;
        t73 t73VarB = g68VarA.b();
        g68 g68VarA2 = t73.a(new pjb(tc7.class, ju3.class));
        g68VarA2.a(new oe4(new pjb(tc7.class, Executor.class), 1, 0));
        g68VarA2.f = qr4.o;
        t73 t73VarB2 = g68VarA2.b();
        g68 g68VarA3 = t73.a(new pjb(eo0.class, ju3.class));
        g68VarA3.a(new oe4(new pjb(eo0.class, Executor.class), 1, 0));
        g68VarA3.f = gf6.o;
        t73 t73VarB3 = g68VarA3.b();
        g68 g68VarA4 = t73.a(new pjb(zte.class, ju3.class));
        g68VarA4.a(new oe4(new pjb(zte.class, Executor.class), 1, 0));
        g68VarA4.f = lu7.b;
        return p23.B(t73VarB, t73VarB2, t73VarB3, g68VarA4.b());
    }
}
