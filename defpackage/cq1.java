package defpackage;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes.dex */
public final class cq1 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final r7e e;
    public final t97 f;
    public final t97 g;
    public final t97 h;
    public final t97 i;
    public final t97 j = ez3.O(3, new di1(24));
    public final t97 k = ez3.O(3, new di1(25));

    public cq1(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5) {
        this.a = t97Var4;
        this.b = t97Var5;
        this.c = t97Var3;
        this.d = t97Var2;
        this.e = new r7e(new xq(4, t97Var2));
        this.f = ez3.O(3, new xq(5, t97Var));
        this.g = ez3.O(3, new xq(6, t97Var));
        this.h = ez3.O(3, new xq(7, t97Var));
        this.i = ez3.O(3, new xq(8, t97Var));
    }

    public static wna b(CharSequence charSequence, String str, Bitmap bitmap) {
        IconCompat iconCompat;
        if (!(!h0e.c0(charSequence))) {
            charSequence = h0e.c0(str) ^ true ? str : "...";
        }
        if (bitmap != null) {
            iconCompat = new IconCompat(5);
            iconCompat.b = bitmap;
        } else {
            iconCompat = null;
        }
        wna wnaVar = new wna();
        wnaVar.a = charSequence;
        wnaVar.b = iconCompat;
        wnaVar.c = null;
        wnaVar.d = null;
        wnaVar.e = false;
        wnaVar.f = true;
        return wnaVar;
    }

    public final void a() {
        udd.q("CallsNotification", "cancel call notification");
        e().b.cancel(null, 239);
        e().b.cancel(null, 240);
    }

    public final Notification c(Context context, k11 k11Var, boolean z, boolean z2) {
        udd.q("CallsNotification", "createTempNotification");
        CharSequence charSequence = k11Var.b;
        if (charSequence == null) {
            charSequence = (String) this.f.getValue();
        }
        String str = !z2 ? (String) this.i.getValue() : z ? (String) this.h.getValue() : (String) this.g.getValue();
        int iIntValue = z ? ((Number) this.k.getValue()).intValue() : ((Number) this.j.getValue()).intValue();
        ((o7a) this.d.getValue()).m();
        ((o54) this.c.getValue()).getClass();
        un9 un9Var = new un9(context, "ru.oneme.app.new.activeCalls");
        un9Var.k = -1;
        un9Var.v = "call";
        un9Var.F.icon = iIntValue;
        un9Var.e = un9.c(charSequence);
        un9Var.f = un9.c(str);
        return un9Var.b();
    }

    public final h91 d() {
        return (h91) this.b.getValue();
    }

    public final ip9 e() {
        return (ip9) this.e.getValue();
    }
}
