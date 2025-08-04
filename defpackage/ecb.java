package defpackage;

import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public final class ecb extends gcb {
    public final int a;

    public ecb(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ecb) && kjd.p(this.a, ((ecb) obj).a);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.a;
    }

    public final String toString() {
        return wn6.i("Loading(itemViewType=", kjd.P(this.a), ")");
    }
}
