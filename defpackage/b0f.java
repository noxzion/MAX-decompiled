package defpackage;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class b0f {
    public final qhe a;
    public final t97 b = ez3.O(3, new opd(23));
    public final ArrayList c;

    public b0f(qhe qheVar) {
        this.a = qheVar;
        ez3.O(3, new opd(24));
        this.c = new ArrayList();
    }

    public static final void a(int i, int i2, float f, float[] fArr) {
        float f2 = i / 2.0f;
        float f3 = i2 / 2.0f;
        double d = f;
        float fCos = (float) Math.cos(Math.toRadians(d));
        float fSin = (float) Math.sin(Math.toRadians(d));
        float fAbs = Math.abs(f2 / fCos);
        float fAbs2 = Math.abs(f3 / fSin);
        wia wiaVar = fAbs >= fAbs2 ? new wia(Float.valueOf(Math.abs(fAbs2 * fCos)), Float.valueOf(f3)) : new wia(Float.valueOf(f2), Float.valueOf(Math.abs(fAbs * fSin)));
        float fFloatValue = ((Number) wiaVar.a).floatValue();
        float fFloatValue2 = ((Number) wiaVar.b).floatValue();
        if (fCos >= 0.0f && fSin >= 0.0f) {
            fArr[0] = f2 + fFloatValue;
            fArr[1] = f3 - fFloatValue2;
            return;
        }
        if (fCos < 0.0f && fSin >= 0.0f) {
            fArr[0] = f2 - fFloatValue;
            fArr[1] = f3 - fFloatValue2;
        } else if (fCos < 0.0f && fSin < 0.0f) {
            fArr[0] = f2 - fFloatValue;
            fArr[1] = f3 + fFloatValue2;
        } else {
            if (fCos < 0.0f || fSin >= 0.0f) {
                return;
            }
            fArr[0] = f2 + fFloatValue;
            fArr[1] = f3 + fFloatValue2;
        }
    }
}
