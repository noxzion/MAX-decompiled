package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class vt extends lbe {
    public Map X;
    public Map Y;
    public List Z;
    public long c;
    public List o;
    public Map w0;
    public Map x0;

    public vt(ws8 ws8Var) {
        super(ws8Var);
        if (this.o == null) {
            this.o = Collections.emptyList();
        }
        if (this.X == null) {
            this.X = Collections.emptyMap();
        }
        if (this.Y == null) {
            this.Y = Collections.emptyMap();
        }
        if (this.Z == null) {
            this.Z = Collections.emptyList();
        }
        if (this.w0 == null) {
            this.w0 = Collections.emptyMap();
        }
        if (this.x0 == null) {
            this.x0 = Collections.emptyMap();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0011  */
    /* JADX WARN: Type inference failed for: r4v40, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v41, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v42, types: [java.util.ArrayList] */
    @Override // defpackage.lbe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(defpackage.ws8 r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 904
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vt.b(ws8, java.lang.String):void");
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{sync=" + this.c + ", sections=" + ete.p(this.o) + ", stickersUpdates=" + ete.R(this.X) + ", stickersSetsUpdates=" + ete.R(this.Y) + ", stickersOrder=" + ete.p(this.Z) + ", animojiUpdates=" + ete.R(this.w0) + ", animojiSetsUpdates=" + ete.R(this.x0) + "}";
    }
}
