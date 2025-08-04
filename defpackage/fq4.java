package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import java.util.List;

/* loaded from: classes.dex */
public final class fq4 extends ahd {
    public final /* synthetic */ int B0;
    public final Object C0;

    public fq4(List list) {
        this.B0 = 0;
        byte[] bArr = (byte[]) list.get(0);
        int length = bArr.length;
        int i = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
        int i2 = (bArr[3] & 255) | ((bArr[2] & 255) << 8);
        l83 l83Var = new l83();
        Paint paint = new Paint();
        l83Var.a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        l83Var.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        l83Var.c = new Canvas();
        l83Var.d = new iq4(719, 575, 0, 719, 0, 575);
        l83Var.e = new gq4(0, new int[]{0, -1, -16777216, -8421505}, l83.k(), l83.l());
        l83Var.f = new sq4(i, i2, 0);
        this.C0 = l83Var;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        */
    @Override // defpackage.ahd
    public final defpackage.g1e b(int r47, byte[] r48, boolean r49) {
        /*
            Method dump skipped, instructions count: 1232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fq4.b(int, byte[], boolean):g1e");
    }

    public fq4() {
        this.B0 = 1;
        this.C0 = new yze(3, false);
    }
}
