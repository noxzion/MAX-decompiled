package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class ht extends lbe {
    public List X;
    public List Y;
    public List c;
    public List o;

    public ht(ws8 ws8Var) {
        super(ws8Var);
        if (this.c == null) {
            this.c = Collections.emptyList();
        }
        if (this.o == null) {
            this.o = Collections.emptyList();
        }
        if (this.X == null) {
            this.X = Collections.emptyList();
        }
        if (this.Y == null) {
            this.Y = Collections.emptyList();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:454:0x0282 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:469:0x05ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.lbe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(defpackage.ws8 r39, java.lang.String r40) {
        /*
            Method dump skipped, instructions count: 1766
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ht.b(ws8, java.lang.String):void");
    }

    @Override // defpackage.eae
    public final String toString() {
        int iP = ete.p(this.c);
        int iP2 = ete.p(this.o);
        int iP3 = ete.p(this.X);
        int iP4 = ete.p(this.Y);
        StringBuilder sbI = rf0.i("{stickers=", iP, "stickerSets=", iP2, "animojis=");
        sbI.append(iP3);
        sbI.append("animojiSets=");
        sbI.append(iP4);
        sbI.append("}");
        return sbI.toString();
    }
}
