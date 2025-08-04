package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlinx.coroutines.internal.Segment;

/* loaded from: classes.dex */
public final class ixc extends Segment {
    public final /* synthetic */ AtomicReferenceArray a;

    public ixc(long j, ixc ixcVar, int i) {
        super(j, ixcVar, i);
        this.a = new AtomicReferenceArray(hxc.f);
    }

    @Override // kotlinx.coroutines.internal.Segment
    public final int getNumberOfSlots() {
        return hxc.f;
    }

    @Override // kotlinx.coroutines.internal.Segment
    public final void onCancellation(int i, Throwable th, hu3 hu3Var) {
        this.a.set(i, hxc.e);
        onSlotCleaned();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.id + ", hashCode=" + hashCode() + ']';
    }
}
