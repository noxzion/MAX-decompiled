package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.b;

/* loaded from: classes.dex */
public final class d83 extends b97 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ e83 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d83(b bVar, int i) {
        super(0);
        this.a = i;
        this.b = bVar;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                e83 e83Var = this.b;
                return new alc(e83Var.getApplication(), e83Var, e83Var.getIntent() != null ? e83Var.getIntent().getExtras() : null);
            case 1:
                this.b.reportFullyDrawn();
                return jue.a;
            case 2:
                e83 e83Var2 = this.b;
                return new r16(e83Var2.Y, new d83((b) e83Var2, 1));
            default:
                b bVar = (b) this.b;
                ex9 ex9Var = new ex9(new u73(bVar, 1));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (hhd.f(Looper.myLooper(), Looper.getMainLooper())) {
                        bVar.a.a(new y73(ex9Var, 0, bVar));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new dr1(bVar, 8, ex9Var));
                    }
                }
                return ex9Var;
        }
    }
}
