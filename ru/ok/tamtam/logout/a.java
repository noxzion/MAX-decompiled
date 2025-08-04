package ru.ok.tamtam.logout;

import defpackage.ac7;
import defpackage.ez3;
import defpackage.ik5;
import defpackage.s0c;
import defpackage.t0c;
import defpackage.ucd;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public interface a {
    default Object a(Continuation continuation) {
        return ez3.D(new ik5(new s0c(((LogoutEventsByBus) this).b), 2), continuation);
    }

    void b();

    default t0c c(ac7 ac7Var) {
        return ez3.d0(new ik5(new s0c(((LogoutEventsByBus) this).b), 13), ac7Var, ucd.b, Boolean.FALSE);
    }
}
