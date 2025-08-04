package defpackage;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class wh5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ bi5 b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ zh5 o;

    public /* synthetic */ wh5(bi5 bi5Var, TextView textView, zh5 zh5Var, int i) {
        this.a = i;
        this.b = bi5Var;
        this.c = textView;
        this.o = zh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bi5 bi5Var = this.b;
                boolean z = bi5Var.b;
                zh5 zh5Var = this.o;
                TextView textView = this.c;
                if (!z) {
                    textView.invalidate();
                    zh5Var.c.set(false);
                    break;
                } else {
                    afa.a(textView, new wh5(textView, textView, bi5Var, zh5Var));
                    break;
                }
            case 1:
                bi5 bi5Var2 = this.b;
                boolean z2 = bi5Var2.b;
                zh5 zh5Var2 = this.o;
                TextView textView2 = this.c;
                if (!z2) {
                    textView2.invalidate();
                    zh5Var2.c.set(false);
                    break;
                } else {
                    afa.a(textView2, new wh5(textView2, textView2, bi5Var2, zh5Var2));
                    break;
                }
            default:
                tge.b(this.c, this.b);
                this.o.c.set(false);
                break;
        }
    }

    public wh5(View view, TextView textView, bi5 bi5Var, zh5 zh5Var) {
        this.a = 2;
        this.c = textView;
        this.b = bi5Var;
        this.o = zh5Var;
    }
}
