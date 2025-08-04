package defpackage;

import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes2.dex */
public abstract class fy implements Serializable {
    public final e00 a;
    public final boolean b;
    public final boolean c;

    public fy(e00 e00Var, boolean z, boolean z2) {
        this.a = e00Var;
        this.b = z;
        this.c = z2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:870:0x0e5a, code lost:
    
        if (r15 != 0) goto L872;
     */
    /* JADX WARN: Code restructure failed: missing block: B:871:0x0e5c, code lost:
    
        r15 = r143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:872:0x0e5e, code lost:
    
        r149 = r15;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:763:0x0c5b. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:1023:0x1433  */
    /* JADX WARN: Removed duplicated region for block: B:1026:0x143e  */
    /* JADX WARN: Removed duplicated region for block: B:1159:0x0e5a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x07ed  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x087e  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x08fc  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x09b9 A[PHI: r138
  0x09b9: PHI (r138v33 int) = (r138v25 int), (r138v26 int), (r138v27 int), (r138v28 int), (r138v29 int), (r138v30 int), (r138v31 int), (r138v34 int) binds: [B:661:0x0a0d, B:657:0x0a00, B:653:0x09f3, B:649:0x09e6, B:645:0x09db, B:641:0x09d0, B:637:0x09c5, B:634:0x09b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:709:0x0b89 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:722:0x0bce A[PHI: r137
  0x0bce: PHI (r137v23 int) = 
  (r137v12 int)
  (r137v13 int)
  (r137v14 int)
  (r137v15 int)
  (r137v16 int)
  (r137v17 int)
  (r137v18 int)
  (r137v19 int)
  (r137v20 int)
  (r137v21 int)
  (r137v24 int)
 binds: [B:760:0x0c55, B:756:0x0c48, B:752:0x0c3b, B:748:0x0c2e, B:744:0x0c21, B:740:0x0c14, B:736:0x0c07, B:732:0x0bf8, B:728:0x0bea, B:724:0x0bda, B:721:0x0bcc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:798:0x0ce0  */
    /* JADX WARN: Removed duplicated region for block: B:868:0x0e4f A[LOOP:14: B:850:0x0e22->B:868:0x0e4f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:908:0x102e  */
    /* JADX WARN: Removed duplicated region for block: B:911:0x1038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.fy b(defpackage.ws8 r159) {
        /*
            Method dump skipped, instructions count: 7450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fy.b(ws8):fy");
    }

    public HashMap a() {
        HashMap map = new HashMap();
        map.put("_type", this.a.a);
        return map;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Attach{type=");
        sb.append(this.a);
        sb.append(", deleted=");
        sb.append(this.b);
        sb.append(", sensitive=");
        return hr1.j(sb, this.c, "}");
    }
}
