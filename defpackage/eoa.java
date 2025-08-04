package defpackage;

/* loaded from: classes2.dex */
public final class eoa extends lbe {
    public int X;
    public int Y;
    public int Z;
    public String c;
    public int o;
    public int w0;
    public int x0;

    public eoa(ws8 ws8Var) {
        super(ws8Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0010  */
    @Override // defpackage.lbe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(defpackage.ws8 r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eoa.b(ws8, java.lang.String):void");
    }

    @Override // defpackage.eae
    public final String toString() {
        String strV = r1g.v(this.c);
        int i = this.o;
        int i2 = this.X;
        int i3 = this.Y;
        int i4 = this.w0;
        int i5 = this.Z;
        int i6 = this.x0;
        StringBuilder sb = new StringBuilder("{token='");
        sb.append(strV);
        sb.append("', retries=");
        sb.append(i);
        sb.append(", codeDelay=");
        th2.l(sb, i2, ", codeLength=", i3, ", tokenType=");
        sb.append(us8.q(i4));
        sb.append(", callDelay=");
        sb.append(i5);
        sb.append(", requestType=");
        sb.append(i6 != 1 ? i6 != 2 ? i6 != 3 ? i6 != 4 ? "null" : "CALL" : "CALL_DELAY" : "SMS" : "UNKNOWN");
        sb.append("}");
        return sb.toString();
    }
}
