package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.carousel.CarouselLayoutManager;
import java.util.Iterator;
import one.me.calls.ui.ui.call.panels.CallEventsWidget;
import one.me.chatscreen.ChatScreen;
import one.me.chatscreen.mediabar.MediaBarWidget;

/* loaded from: classes.dex */
public final /* synthetic */ class s41 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s41(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                Iterator it = ((CallEventsWidget) obj).c.iterator();
                while (it.hasNext()) {
                    ((kg1) it.next()).a.B0.c();
                }
                break;
            case 1:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) obj;
                carouselLayoutManager.getClass();
                if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                    view.post(new ds1(8, carouselLayoutManager));
                    break;
                }
            case 2:
                k77[] k77VarArr = ChatScreen.n1;
                ChatScreen chatScreen = (ChatScreen) obj;
                if (chatScreen.getView() != null) {
                    int measuredHeight = view.getMeasuredHeight() - view.getPaddingBottom();
                    ViewGroup.LayoutParams layoutParams = chatScreen.H0().getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (measuredHeight != (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0)) {
                        ((ViewGroup.MarginLayoutParams) chatScreen.H0().getLayoutParams()).bottomMargin = Math.max(measuredHeight, a24.X(48 * dh4.c().getDisplayMetrics().density));
                    }
                    if (measuredHeight != chatScreen.K0().getPaddingBottom()) {
                        ViewGroup.LayoutParams layoutParams2 = chatScreen.K0().getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                        if (marginLayoutParams2 != null) {
                            marginLayoutParams2.bottomMargin = measuredHeight;
                        }
                    }
                    int measuredHeight2 = view.getMeasuredHeight();
                    k77[] k77VarArr2 = ChatScreen.n1;
                    k77 k77Var = k77VarArr2[14];
                    n0c n0cVar = chatScreen.Y0;
                    if (measuredHeight2 != ((LinearLayout) n0cVar.T0(chatScreen, k77Var)).getPaddingBottom()) {
                        LinearLayout linearLayout = (LinearLayout) n0cVar.T0(chatScreen, k77VarArr2[14]);
                        linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), view.getMeasuredHeight());
                        break;
                    }
                }
                break;
            case 3:
                k77[] k77VarArr3 = MediaBarWidget.h1;
                MediaBarWidget mediaBarWidget = (MediaBarWidget) obj;
                mediaBarWidget.getClass();
                k77 k77Var2 = MediaBarWidget.h1[7];
                az1 az1Var = (az1) mediaBarWidget.C0.getValue();
                az1Var.setPadding(az1Var.getPaddingLeft(), az1Var.getPaddingTop(), az1Var.getPaddingRight(), i4 - i2);
                break;
            default:
                k3b k3bVar = (k3b) obj;
                k3bVar.getClass();
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    k3bVar.b();
                    k3bVar.a(true);
                    break;
                }
                break;
        }
    }
}
