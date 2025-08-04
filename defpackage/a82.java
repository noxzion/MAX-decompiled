package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a82 extends l5e implements i26 {
    public final /* synthetic */ List A0;
    public final /* synthetic */ b92 B0;
    public final /* synthetic */ boolean C0;
    public final /* synthetic */ String D0;
    public boolean X;
    public b92 Y;
    public String Z;
    public Collection w0;
    public Iterator x0;
    public Collection y0;
    public int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a82(List list, b92 b92Var, boolean z, String str, Continuation continuation) {
        super(2, continuation);
        this.A0 = list;
        this.B0 = b92Var;
        this.C0 = z;
        this.D0 = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((a82) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new a82(this.A0, this.B0, this.C0, this.D0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00eb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fa A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0098 -> B:23:0x009b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00a2 -> B:25:0x00a6). Please report as a decompilation issue!!! */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a82.o(java.lang.Object):java.lang.Object");
    }
}
