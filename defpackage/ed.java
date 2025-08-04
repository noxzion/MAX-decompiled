package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import one.me.android.concurrent.SingleCoreActivity;

/* loaded from: classes.dex */
public final class ed implements pf4 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ed(t97 t97Var, t97 t97Var2, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = t97Var;
                this.c = t97Var2;
                this.d = new t0c(hrd.a(Collections.singletonList(new z14(System.nanoTime(), new lge("Пуши заново"), phc.O1, null, null, 24))));
                break;
            default:
                long jNanoTime = System.nanoTime();
                this.b = t97Var;
                this.c = t97Var2;
                this.d = new t0c(hrd.a(Collections.singletonList(new z14(jNanoTime, new lge("Отправить аналитику"), phc.W, null, null, 24))));
                break;
        }
    }

    @Override // defpackage.pf4
    public final zqd c() {
        switch (this.a) {
            case 0:
                return (t0c) this.d;
            case 1:
                return (t0c) this.d;
            default:
                return (grd) this.c;
        }
    }

    @Override // defpackage.pf4
    public final void d(z14 z14Var) {
        switch (this.a) {
            case 0:
                in7.g((in7) ((t97) this.c).getValue(), true, 2);
                hba hbaVar = (hba) ((t97) this.b).getValue();
                hbaVar.i("Логи отправлены");
                hbaVar.j();
                break;
            case 1:
                zb9 zb9Var = new zb9((Object) null);
                Iterator it = ((t52) ((t97) this.b).getValue()).w(null).iterator();
                while (it.hasNext()) {
                    i22 i22Var = (i22) it.next();
                    if (i22Var.b.m > 0) {
                        zb9Var.a(i22Var.a);
                    }
                }
                ((p7a) ((t97) this.c).getValue()).g(zb9Var);
                break;
            default:
                udd.q(hhd.class.getName(), "switch");
                Context context = (Context) this.b;
                try {
                    context.getPackageManager().setComponentEnabledSetting(new ComponentName("ru.oneme.app", SingleCoreActivity.class.getName()), hhd.G(context) ? 2 : 1, 1);
                } catch (Throwable th) {
                    udd.s(hhd.class.getName(), "fail to update component state", th);
                }
                ((grd) this.c).m(null, e());
                hba hbaVar2 = (hba) ((w4) this.d).c(hba.class);
                hbaVar2.i("Перезапустите приложение");
                hbaVar2.b("Для применения конфига перезапустите приложение");
                hbaVar2.j();
                break;
        }
    }

    public List e() {
        SpannedString spannedString;
        boolean zG = hhd.G((Context) this.b);
        long jNanoTime = System.nanoTime();
        lge lgeVar = new lge("Включить single-core mode");
        if (zG) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            udd.d(spannableStringBuilder, "включено‼️", new gu5(-65536));
            spannedString = new SpannedString(spannableStringBuilder);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            udd.d(spannableStringBuilder2, "выключено", new gu5(Color.parseColor("#4CAF50")));
            spannedString = new SpannedString(spannableStringBuilder2);
        }
        return Collections.singletonList(new z14(jNanoTime, lgeVar, 0, new lge(spannedString), new y14(zG), 4));
    }

    public ed(w4 w4Var) {
        this.a = 2;
        this.d = w4Var;
        this.b = (Context) w4Var.c(Context.class);
        this.c = hrd.a(e());
    }
}
