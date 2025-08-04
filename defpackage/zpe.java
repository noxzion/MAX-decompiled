package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.SystemClock;
import ru.ok.tamtam.ExceptionHandler$HandledException;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class zpe {
    public final /* synthetic */ t97 a;
    public final /* synthetic */ t97 b;
    public final /* synthetic */ t97 c;
    public final /* synthetic */ t97 d;
    public final /* synthetic */ t97 e;
    public final /* synthetic */ t97 f;
    public final /* synthetic */ t97 g;

    public zpe(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, r7e r7eVar) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
        this.e = r7eVar;
        this.f = t97Var5;
        this.g = t97Var6;
    }

    public final void a(hi5 hi5Var) {
        bd bdVar = (bd) this.a.getValue();
        wd3 wd3VarB = ((ed3) this.b.getValue()).b();
        boolean zD = ((rf4) this.c.getValue()).d();
        if (bdVar.a().c()) {
            return;
        }
        a07 a07Var = new a07();
        a07Var.c = "NET";
        a07Var.o = (String) hi5Var.e;
        int i = hi5Var.d;
        if (i != 0) {
            a07Var.b(Integer.valueOf(i), "sent");
        }
        long j = hi5Var.c;
        if (j != 0) {
            a07Var.b(Long.valueOf(j), "respTime");
        }
        if (hi5Var.b) {
            a07Var.b(Boolean.TRUE, "error");
        }
        String str = (String) hi5Var.f;
        if (!r1g.p(str)) {
            a07Var.b(str, "value");
        }
        a07Var.b(Boolean.valueOf(zD), "background");
        a07Var.b(wd3VarB.a(), "conn");
        bdVar.j(a07Var.d());
    }

    public final long b() {
        ((rf4) this.c.getValue()).getClass();
        return SystemClock.elapsedRealtime();
    }

    public final wd3 c() {
        return ((ed3) this.b.getValue()).b();
    }

    public final void d(String str) {
        ((r4a) ((g15) this.d.getValue())).c(new HandledException(str), true);
    }

    public final void e(Throwable th) {
        ((r4a) ((g15) this.d.getValue())).c(new ExceptionHandler$HandledException(null, th, 1, "ONEME-11028"), true);
    }

    public final boolean f(String str, String str2) {
        vqc vqcVar = (vqc) ((xh0) ((u98) this.g.getValue())).c;
        vqcVar.getClass();
        int iO = (int) vqcVar.o(PmsKey.f78minstickersize, 432);
        int iO2 = (int) vqcVar.o(PmsKey.f69maxstickersize, 512);
        int i = at7.z0;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        int height = bitmapDecodeFile.getHeight();
        int width = bitmapDecodeFile.getWidth();
        if (height >= iO && height <= iO2 && width >= iO && width <= iO2) {
            return false;
        }
        Bitmap bitmapK = at7.K(iO, iO2, bitmapDecodeFile);
        int iE = new v25(str).e(1, "Orientation");
        try {
            at7.N(str2, bitmapK, 100, Bitmap.CompressFormat.PNG);
            bitmapK.recycle();
            bitmapDecodeFile.recycle();
            v25 v25Var = new v25(str2);
            v25Var.F("Orientation", String.valueOf(iE));
            v25Var.B();
            return true;
        } catch (Throwable th) {
            if (bitmapK != null) {
                bitmapK.recycle();
            }
            bitmapDecodeFile.recycle();
            throw th;
        }
    }
}
