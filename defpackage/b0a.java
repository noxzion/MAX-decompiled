package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public final class b0a implements pp7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ w4 b;

    public /* synthetic */ b0a(w4 w4Var, int i) {
        this.a = i;
        this.b = w4Var;
    }

    @Override // defpackage.pp7
    public final void a() {
        switch (this.a) {
            case 0:
                SharedPreferences.Editor editorEdit = ((jg8) km4.y0.n((Context) this.b.c(Context.class)).Y).s().edit();
                bk9.a.getClass();
                editorEdit.putString("nightmode", y76.o(ak9.b));
                editorEdit.apply();
                break;
            default:
                ((zz2) this.b.c(zz2.class)).b();
                break;
        }
    }
}
