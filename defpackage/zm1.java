package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import one.me.login.neuroavatars.NeuroAvatarsScreen;
import one.me.sdk.gallery.MediaGalleryWidget;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes.dex */
public final class zm1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zm1(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                an1 an1Var = (an1) obj2;
                f5f videoLayoutUpdatesController = an1Var.getVideoLayoutUpdatesController();
                if (videoLayoutUpdatesController != null) {
                    videoLayoutUpdatesController.a((View) ((l7c) obj).a, an1Var.z0);
                    return;
                }
                return;
            case 1:
                view.removeOnLayoutChangeListener(this);
                k77[] k77VarArr = MediaGalleryWidget.Z;
                MediaGalleryWidget mediaGalleryWidget = (MediaGalleryWidget) obj2;
                int i9 = mediaGalleryWidget.n0().C0.c;
                int width = (((View) obj).getWidth() / i9) - (mediaGalleryWidget.n0().C0.d - (mediaGalleryWidget.n0().C0.d / i9));
                f56 f56VarM0 = mediaGalleryWidget.m0();
                f56VarM0.getClass();
                taf.o(f56VarM0.c, new c56(width));
                return;
            case 2:
                view.removeOnLayoutChangeListener(this);
                jq8 jq8Var = (jq8) obj2;
                int measuredHeight = jq8Var.c.getMeasuredHeight();
                ImageView imageView = jq8Var.b;
                int measuredHeight2 = imageView.getMeasuredHeight();
                t97 t97Var = jq8Var.w0;
                boolean z = measuredHeight > Math.min(measuredHeight2, ek8.C(t97Var));
                int iC = z ? (int) (ah4.c(jp2.l.g((yq4) obj), jq8Var.getContext()) * 0.2d) : 0;
                jq8Var.a = me4.c(4, dh4.c().getDisplayMetrics().density, iC);
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = jq8Var.a;
                imageView.setLayoutParams(marginLayoutParams);
                if (t97Var.a()) {
                    ImageView imageView2 = (ImageView) t97Var.getValue();
                    ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
                    if (layoutParams2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams2.bottomMargin = jq8Var.a;
                    imageView2.setLayoutParams(marginLayoutParams2);
                }
                ImageView imageView3 = jq8Var.z0;
                ViewGroup.LayoutParams layoutParams3 = imageView3.getLayoutParams();
                if (layoutParams3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams3.bottomMargin = z ? iC : 0;
                imageView3.setLayoutParams(marginLayoutParams3);
                return;
            case 3:
                view.removeOnLayoutChangeListener(this);
                flb flbVar = (flb) obj2;
                if (tge.c(flbVar.getTitleView())) {
                    k77[] k77VarArr2 = MessageWriteWidget.J0;
                    ((MessageWriteWidget) obj).getClass();
                    MessageWriteWidget.A0(flbVar, true);
                    return;
                }
                return;
            case 4:
                view.removeOnLayoutChangeListener(this);
                k77[] k77VarArr3 = NeuroAvatarsScreen.Q0;
                NeuroAvatarsScreen neuroAvatarsScreen = (NeuroAvatarsScreen) obj;
                neuroAvatarsScreen.getClass();
                k77[] k77VarArr4 = NeuroAvatarsScreen.Q0;
                k77 k77Var = k77VarArr4[6];
                n0c n0cVar = neuroAvatarsScreen.z0;
                RecyclerView recyclerView = (RecyclerView) obj2;
                recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), ((View) n0cVar.T0(neuroAvatarsScreen, k77VarArr4[6])).getPaddingBottom() + ((View) n0cVar.T0(neuroAvatarsScreen, k77Var)).getMeasuredHeight());
                return;
            default:
                View view2 = (View) obj2;
                if (view2.getVisibility() == 0) {
                    ((l9e) obj).d(view2);
                    return;
                }
                return;
        }
    }

    public zm1(l9e l9eVar, View view) {
        this.a = 5;
        this.c = l9eVar;
        this.b = view;
    }
}
