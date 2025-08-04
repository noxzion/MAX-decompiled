package defpackage;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xjd extends icc implements i26 {
    public final /* synthetic */ boolean A0 = true;
    public int X;
    public int Y;
    public /* synthetic */ Object Z;
    public Object c;
    public Iterator o;
    public final /* synthetic */ int w0;
    public final /* synthetic */ int x0;
    public final /* synthetic */ Iterator y0;
    public final /* synthetic */ boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xjd(int i, int i2, Iterator it, boolean z, Continuation continuation) {
        super(2, continuation);
        this.w0 = i;
        this.x0 = i2;
        this.y0 = it;
        this.z0 = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xjd) n((gyc) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xjd xjdVar = new xjd(this.w0, this.x0, this.y0, this.z0, continuation);
        xjdVar.Z = obj;
        return xjdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0158  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xjd.o(java.lang.Object):java.lang.Object");
    }
}
