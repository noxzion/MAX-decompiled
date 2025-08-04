package defpackage;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class rw6 implements t97, Serializable {
    public final Object a;

    public rw6(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.t97
    public final boolean a() {
        return true;
    }

    @Override // defpackage.t97
    public final Object getValue() {
        return this.a;
    }

    public final String toString() {
        return String.valueOf(this.a);
    }
}
