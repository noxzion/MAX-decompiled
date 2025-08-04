package defpackage;

import android.graphics.drawable.Animatable;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class m4a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ OneMeDraweeView b;
    public final /* synthetic */ oq6 c;
    public final /* synthetic */ Animatable o;

    public /* synthetic */ m4a(OneMeDraweeView oneMeDraweeView, String str, oq6 oq6Var, Animatable animatable, int i) {
        this.a = i;
        this.b = oneMeDraweeView;
        this.c = oq6Var;
        this.o = animatable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                OneMeDraweeView oneMeDraweeView = this.b;
                oneMeDraweeView.p(this.c, this.o);
                oneMeDraweeView.requestLayout();
                oneMeDraweeView.invalidate();
                break;
            default:
                OneMeDraweeView oneMeDraweeView2 = this.b;
                oneMeDraweeView2.p(this.c, this.o);
                oneMeDraweeView2.requestLayout();
                oneMeDraweeView2.invalidate();
                break;
        }
    }
}
