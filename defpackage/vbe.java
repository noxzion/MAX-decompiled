package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class vbe implements iae, of3 {
    public Object a;

    public static void a(HashSet hashSet, String str) {
        if (r1g.p(str)) {
            return;
        }
        hashSet.add(new File(str));
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        ((Number) obj).longValue();
        ew ewVar = (ew) this.a;
        ydc ydcVar = (ydc) ewVar.b;
        v4b v4bVar = (v4b) ydcVar.b;
        lv3 lv3Var = null;
        if (((Number) ((r7e) v4bVar.c).getValue()).longValue() > 0 && ((Number) ((r7e) v4bVar.b).getValue()).longValue() > 0) {
            twf twfVar = (twf) ydcVar.o;
            u4b u4bVarM = v4b.m();
            twf twfVar2 = u4bVarM == null ? null : new twf(TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime()), u4bVarM);
            u4b u4bVarM2 = v4b.m();
            ydcVar.o = u4bVarM2 == null ? null : new twf(TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime()), u4bVarM2);
            if (twfVar != null && twfVar2 != null) {
                u4b u4bVar = twfVar2.b;
                float f = u4bVar.a + u4bVar.b + u4bVar.c + u4bVar.d;
                r7e r7eVar = (r7e) ydcVar.c;
                float fFloatValue = f / ((Number) r7eVar.getValue()).floatValue();
                u4b u4bVar2 = twfVar.b;
                float fFloatValue2 = fFloatValue - ((u4bVar2.a + (u4bVar2.b + (u4bVar2.c + u4bVar2.d))) / ((Number) r7eVar.getValue()).floatValue());
                float fFloatValue3 = (twfVar2.a - (u4bVar.e / ((Number) r7eVar.getValue()).floatValue())) - (twfVar.a - (u4bVar2.e / ((Number) r7eVar.getValue()).floatValue()));
                if (!Float.isInfinite(fFloatValue3) && !Float.isNaN(fFloatValue3) && fFloatValue3 != 0.0f) {
                    float fLongValue = (fFloatValue2 / fFloatValue3) / ((Number) ((r7e) v4bVar.b).getValue()).longValue();
                    if (0.0f <= fLongValue && fLongValue <= 1.0f) {
                        lv3Var = new lv3(fLongValue);
                    }
                }
            }
        }
        ewVar.o = lv3Var;
    }

    @Override // defpackage.iae
    public void c(lbe lbeVar) {
        qce qceVar = (qce) this.a;
        qceVar.b().a(new sbc(qceVar, 29, lbeVar));
    }

    @Override // defpackage.iae
    public void d(uae uaeVar) {
        qce qceVar = (qce) this.a;
        qceVar.b().a(new rbe(qceVar, uaeVar, 2));
    }

    @Override // defpackage.iae
    public long f() {
        return 0L;
    }
}
