package one.me.chatscreen.mediabar.partialmediaaccess;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.k77;
import defpackage.khb;
import defpackage.m7c;
import defpackage.nl0;
import defpackage.rna;
import defpackage.s16;
import defpackage.t97;
import defpackage.wn6;
import defpackage.x54;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.partialmediaaccess.PartialMediaAccessWidget;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lone/me/chatscreen/mediabar/partialmediaaccess/PartialMediaAccessWidget;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "chat-screen_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class PartialMediaAccessWidget extends Widget {
    public static final /* synthetic */ k77[] o = {new khb(PartialMediaAccessWidget.class, "titleSubtitleContent", "getTitleSubtitleContent()Landroid/widget/LinearLayout;", 0), wn6.e(m7c.a, PartialMediaAccessWidget.class, "content", "getContent()Landroid/widget/LinearLayout;", 0)};
    public final t97 a;
    public final nl0 b;
    public final nl0 c;

    public PartialMediaAccessWidget() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k77 k77Var = o[1];
        return (LinearLayout) this.c.getValue();
    }

    public PartialMediaAccessWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = rna.a.b();
        final int i = 0;
        this.b = binding(new s16(this) { // from class: oja
            public final /* synthetic */ PartialMediaAccessWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i2 = 2;
                Continuation continuation = null;
                PartialMediaAccessWidget partialMediaAccessWidget = this.b;
                int i3 = 3;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = PartialMediaAccessWidget.o;
                        LinearLayout linearLayout = new LinearLayout(partialMediaAccessWidget.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(a24.X(0 * dh4.c().getDisplayMetrics().density), -2, 1.0f));
                        AppCompatTextView appCompatTextView = new AppCompatTextView(linearLayout.getContext(), null);
                        appCompatTextView.setText(k2a.y);
                        appCompatTextView.setPadding(appCompatTextView.getPaddingLeft(), appCompatTextView.getPaddingTop(), appCompatTextView.getPaddingRight(), a24.X(2 * dh4.c().getDisplayMetrics().density));
                        nte.i.b(appCompatTextView, yq4.b);
                        urd.B(new f85(i3, continuation, i2), appCompatTextView);
                        linearLayout.addView(appCompatTextView);
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(linearLayout.getContext(), null);
                        appCompatTextView2.setText(k2a.x);
                        nte.m.b(appCompatTextView2, yq4.b);
                        urd.B(new f85(i3, continuation, i3), appCompatTextView2);
                        linearLayout.addView(appCompatTextView2);
                        linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), a24.X(12 * dh4.c().getDisplayMetrics().density), linearLayout.getPaddingBottom());
                        return linearLayout;
                    default:
                        k77[] k77VarArr2 = PartialMediaAccessWidget.o;
                        LinearLayout linearLayout2 = new LinearLayout(partialMediaAccessWidget.getContext());
                        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                        linearLayout2.setVerticalGravity(16);
                        k77 k77Var = PartialMediaAccessWidget.o[0];
                        linearLayout2.addView((LinearLayout) partialMediaAccessWidget.b.getValue());
                        OneMeButton oneMeButton = new OneMeButton(linearLayout2.getContext(), null);
                        oneMeButton.setText(k2a.w);
                        oneMeButton.setSize(v0a.a);
                        oneMeButton.setMode(u0a.b);
                        oneMeButton.setAppearance(s0a.c);
                        a24.Z(oneMeButton, 300L, new eu5(22, partialMediaAccessWidget));
                        linearLayout2.addView(oneMeButton);
                        float f = 12;
                        float f2 = 4;
                        linearLayout2.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
                        urd.B(new o(3, null, 9), linearLayout2);
                        return linearLayout2;
                }
            }
        });
        final int i2 = 1;
        this.c = binding(new s16(this) { // from class: oja
            public final /* synthetic */ PartialMediaAccessWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i22 = 2;
                Continuation continuation = null;
                PartialMediaAccessWidget partialMediaAccessWidget = this.b;
                int i3 = 3;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = PartialMediaAccessWidget.o;
                        LinearLayout linearLayout = new LinearLayout(partialMediaAccessWidget.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(a24.X(0 * dh4.c().getDisplayMetrics().density), -2, 1.0f));
                        AppCompatTextView appCompatTextView = new AppCompatTextView(linearLayout.getContext(), null);
                        appCompatTextView.setText(k2a.y);
                        appCompatTextView.setPadding(appCompatTextView.getPaddingLeft(), appCompatTextView.getPaddingTop(), appCompatTextView.getPaddingRight(), a24.X(2 * dh4.c().getDisplayMetrics().density));
                        nte.i.b(appCompatTextView, yq4.b);
                        urd.B(new f85(i3, continuation, i22), appCompatTextView);
                        linearLayout.addView(appCompatTextView);
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(linearLayout.getContext(), null);
                        appCompatTextView2.setText(k2a.x);
                        nte.m.b(appCompatTextView2, yq4.b);
                        urd.B(new f85(i3, continuation, i3), appCompatTextView2);
                        linearLayout.addView(appCompatTextView2);
                        linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), a24.X(12 * dh4.c().getDisplayMetrics().density), linearLayout.getPaddingBottom());
                        return linearLayout;
                    default:
                        k77[] k77VarArr2 = PartialMediaAccessWidget.o;
                        LinearLayout linearLayout2 = new LinearLayout(partialMediaAccessWidget.getContext());
                        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                        linearLayout2.setVerticalGravity(16);
                        k77 k77Var = PartialMediaAccessWidget.o[0];
                        linearLayout2.addView((LinearLayout) partialMediaAccessWidget.b.getValue());
                        OneMeButton oneMeButton = new OneMeButton(linearLayout2.getContext(), null);
                        oneMeButton.setText(k2a.w);
                        oneMeButton.setSize(v0a.a);
                        oneMeButton.setMode(u0a.b);
                        oneMeButton.setAppearance(s0a.c);
                        a24.Z(oneMeButton, 300L, new eu5(22, partialMediaAccessWidget));
                        linearLayout2.addView(oneMeButton);
                        float f = 12;
                        float f2 = 4;
                        linearLayout2.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
                        urd.B(new o(3, null, 9), linearLayout2);
                        return linearLayout2;
                }
            }
        });
    }

    public /* synthetic */ PartialMediaAccessWidget(Bundle bundle, int i, x54 x54Var) {
        this((i & 1) != 0 ? null : bundle);
    }
}
