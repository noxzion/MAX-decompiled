package defpackage;

import android.content.Context;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class wxc {
    public final Context a;
    public final t97 b;
    public final t97 c;
    public final r7e d;
    public final t97 e;
    public final dbc f;
    public final dbc g;

    public wxc(Context context, t97 t97Var, t97 t97Var2, t97 t97Var3, nge ngeVar, int i) {
        this.a = context;
        this.b = t97Var;
        this.c = t97Var2;
        this.d = new r7e(new jw8(i, 1));
        this.e = t97Var3;
        this.f = new dbc(new u5b(18, this));
        this.g = new dbc(new nya(ngeVar, 13, this));
    }

    public static /* synthetic */ Layout b(wxc wxcVar, String str, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        return wxcVar.a(0, str, z);
    }

    public final Layout a(int i, CharSequence charSequence, boolean z) {
        r7e r7eVar = this.d;
        Layout layout = (Layout) ((kr7) r7eVar.getValue()).c(charSequence);
        if (layout != null) {
            return layout;
        }
        t97 t97Var = this.c;
        t97 t97Var2 = this.b;
        dbc dbcVar = this.g;
        if (!z) {
            Layout layoutA = ((p97) t97Var2.getValue()).a(charSequence, (TextPaint) dbcVar.getValue(), ((p0a) ((jr0) t97Var.getValue())).a() - i, 1, false, TextUtils.TruncateAt.END);
            ((kr7) r7eVar.getValue()).d(charSequence, layoutA);
            return layoutA;
        }
        Layout layoutD = xy6.d(this.a, (p97) t97Var2.getValue(), charSequence, ((p0a) ((jr0) t97Var.getValue())).a() - i, (TextPaint) dbcVar.getValue(), new u1c(6));
        ((kr7) r7eVar.getValue()).d(charSequence, layoutD);
        return layoutD;
    }

    public final void c() {
        r7e r7eVar = this.d;
        if (r7eVar.a()) {
            ((kr7) r7eVar.getValue()).i(-1);
            this.f.b();
            this.g.b();
        }
    }

    public wxc(t97 t97Var, t97 t97Var2, t97 t97Var3, Context context) {
        this(context, t97Var, t97Var2, t97Var3, jp2.i, 200);
    }
}
