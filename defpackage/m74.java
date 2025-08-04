package defpackage;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import androidx.media3.transformer.ExportException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m74 implements l13 {
    public final int X;
    public final Context a;
    public final pv0 b;
    public v3f c;
    public boolean o;

    public m74(Context context) {
        this.a = context.getApplicationContext();
        this.b = pv0.X;
        this.c = v3f.i;
        this.o = true;
        this.X = -2000;
    }

    public static ExportException a(xu5 xu5Var, String str) {
        return ExportException.c(new IllegalArgumentException(str), 4003, new od3(xu5Var.toString(), null, c49.k(xu5Var.n), false));
    }

    public static ws6 b(ws6 ws6Var, n74 n74Var) {
        ArrayList arrayList = new ArrayList(ws6Var.size());
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < ws6Var.size(); i2++) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) ws6Var.get(i2);
            int iA = n74Var.a(mediaCodecInfo);
            if (iA != Integer.MAX_VALUE) {
                if (iA < i) {
                    arrayList.clear();
                    arrayList.add(mediaCodecInfo);
                    i = iA;
                } else if (iA == i) {
                    arrayList.add(mediaCodecInfo);
                }
            }
        }
        return ws6.j(arrayList);
    }

    @Override // defpackage.l13
    public boolean d() {
        return !this.c.equals(v3f.i);
    }

    @Override // defpackage.l13
    public w54 f(xu5 xu5Var) throws ExportException {
        if (xu5Var.i == -1) {
            uu5 uu5VarA = xu5Var.a();
            uu5VarA.b(131072);
            xu5Var = uu5VarA.a();
        }
        xu5 xu5Var2 = xu5Var;
        String str = xu5Var2.n;
        oyb.g(str);
        MediaFormat mediaFormatL = iu7.l(xu5Var2);
        ws6 ws6VarF = by4.f(str);
        if (ws6VarF.isEmpty()) {
            throw a(xu5Var2, "No audio media codec found");
        }
        return new w54(this.a, xu5Var2, mediaFormatL, ((MediaCodecInfo) ws6VarF.get(0)).getName(), false, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    @Override // defpackage.l13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.w54 n(defpackage.xu5 r19) throws androidx.media3.transformer.ExportException {
        /*
            Method dump skipped, instructions count: 821
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m74.n(xu5):w54");
    }

    public m74(m74 m74Var) {
        this.a = m74Var.a;
        this.b = m74Var.b;
        this.c = m74Var.c;
        this.o = m74Var.o;
        this.X = m74Var.X;
    }
}
