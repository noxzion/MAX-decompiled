package ru.ok.tamtam.login;

import androidx.annotation.Keep;
import defpackage.a1e;
import defpackage.hcd;
import defpackage.icd;
import defpackage.n1g;
import defpackage.n3a;
import defpackage.pae;
import defpackage.s0c;
import defpackage.to7;
import defpackage.tt0;
import defpackage.uo7;
import defpackage.xs7;
import kotlin.Metadata;
import kotlinx.coroutines.internal.ContextScope;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lru/ok/tamtam/login/LoginEventsByBus;", "Luo7;", "Lto7;", "event", "Ljue;", "onEvent", "(Lto7;)V", "tamtam-android-sdk_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
final class LoginEventsByBus implements uo7 {
    public final hcd a = icd.b(0, 0, 0, 7);
    public final ContextScope b;

    public LoginEventsByBus(tt0 tt0Var, pae paeVar) {
        this.b = n1g.a(((n3a) paeVar).c().getImmediate());
        tt0Var.d(this);
    }

    @a1e
    @Keep
    public final void onEvent(to7 event) {
        xs7.E(this.b, null, null, new a(this, event, null), 3);
    }

    @Override // defpackage.uo7
    public final s0c stream() {
        return new s0c(this.a);
    }
}
