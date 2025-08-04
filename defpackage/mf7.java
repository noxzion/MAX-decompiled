package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes2.dex */
public final /* synthetic */ class mf7 implements kf7 {
    public final /* synthetic */ rf7 a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mf7(rf7 rf7Var, Object obj) {
        this.a = rf7Var;
        this.b = obj;
    }

    @Override // defpackage.kf7
    public void b(View view, String str) {
        this.a.b(view, str, sf7.Y, (ClickableSpan) this.b);
    }
}
