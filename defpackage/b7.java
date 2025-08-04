package defpackage;

import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public final class b7 implements q8b {
    public final int a;
    public final o7d b;
    public final int c;

    public /* synthetic */ b7(int i, o7d o7dVar) {
        this(i, o7dVar, LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b7)) {
            return false;
        }
        b7 b7Var = (b7) obj;
        return this.a == b7Var.a && hhd.f(this.b, b7Var.b) && jjd.m(this.c, b7Var.c);
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        if (pg7Var instanceof b7) {
            return this.a == ((b7) pg7Var).a;
        }
        return false;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.c;
    }

    @Override // defpackage.pg7
    public final boolean t(Object obj) {
        pg7 pg7Var = (pg7) obj;
        if ((pg7Var instanceof b7) && !(((b7) pg7Var).b.Z instanceof z6d)) {
            return equals(pg7Var);
        }
        return false;
    }

    public final String toString() {
        return "ActionItem(actionId=" + this.a + ", model=" + this.b + ", itemViewType=" + jjd.R(this.c) + ")";
    }

    public b7(int i, o7d o7dVar, int i2) {
        this.a = i;
        this.b = o7dVar;
        this.c = i2;
    }
}
