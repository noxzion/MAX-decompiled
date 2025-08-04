package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import one.me.mediapicker.MediaPickerScreen;
import one.me.sdk.gallery.selectalbum.SelectAlbumWidget;

/* loaded from: classes2.dex */
public final /* synthetic */ class f98 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MediaPickerScreen b;

    public /* synthetic */ f98(MediaPickerScreen mediaPickerScreen, int i) {
        this.a = i;
        this.b = mediaPickerScreen;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        View viewFindViewById;
        int i = 0;
        MediaPickerScreen mediaPickerScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = MediaPickerScreen.F0;
                if (!(((n98) mediaPickerScreen.w0.getValue()).A0.a.getValue() instanceof cq3)) {
                    k77[] k77VarArr2 = MediaPickerScreen.F0;
                    k77 k77Var = k77VarArr2[3];
                    ((az1) mediaPickerScreen.y0.getValue()).setVisibility(0);
                    k77 k77Var2 = k77VarArr2[7];
                    ((View) mediaPickerScreen.C0.getValue()).setVisibility(0);
                    k77 k77Var3 = k77VarArr2[2];
                    n0c n0cVar = mediaPickerScreen.x0;
                    ax2 ax2Var = (ax2) n0cVar.T0(mediaPickerScreen, k77Var3);
                    if (!hhd.f(ax2Var.b(), "SELECT_ALBUM_WIDGET_TAG")) {
                        vgc vgcVar = new vgc(new SelectAlbumWidget(mediaPickerScreen.c, null), null, null, null, false, -1);
                        vgcVar.d("SELECT_ALBUM_WIDGET_TAG");
                        ax2Var.a.R(vgcVar);
                    }
                    rr3 rr3VarA = ((ax2) n0cVar.T0(mediaPickerScreen, k77VarArr2[2])).a();
                    SelectAlbumWidget selectAlbumWidget = rr3VarA instanceof SelectAlbumWidget ? (SelectAlbumWidget) rr3VarA : null;
                    if (selectAlbumWidget != null) {
                        View view = selectAlbumWidget.getView();
                        if (view != null && (viewFindViewById = view.findViewById(s9a.d)) != null) {
                            int height = viewFindViewById.getHeight();
                            k77 k77Var4 = k77VarArr2[4];
                            mediaPickerScreen.z0.b(mediaPickerScreen, Integer.valueOf(height));
                            urd.B(new a3(3, null, 2), viewFindViewById);
                        }
                        selectAlbumWidget.o0();
                    }
                }
                return jue.a;
            case 1:
                k77[] k77VarArr3 = MediaPickerScreen.F0;
                return new qvc((gl7) a98.a.getAccessor().c(gl7.class), new evc(mediaPickerScreen.m0().w0, false));
            case 2:
                k77[] k77VarArr4 = MediaPickerScreen.F0;
                return new n98(mediaPickerScreen.m0(), (qvc) mediaPickerScreen.Z.getValue(), (f56) mediaPickerScreen.Y.getValue());
            case 3:
                k77[] k77VarArr5 = MediaPickerScreen.F0;
                az1 az1Var = new az1(mediaPickerScreen.getContext());
                az1Var.setId(q6a.a);
                az1Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                az1Var.setVisibility(8);
                return az1Var;
            case 4:
                k77[] k77VarArr6 = MediaPickerScreen.F0;
                az1 az1Var2 = new az1(mediaPickerScreen.getContext());
                az1Var2.setId(q6a.b);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                az1Var2.setLayoutParams(layoutParams);
                return az1Var2;
            case 5:
                k77[] k77VarArr7 = MediaPickerScreen.F0;
                nea neaVar = new nea(mediaPickerScreen.getContext(), 6);
                neaVar.setId(q6a.e);
                neaVar.setTitle(r6a.a);
                neaVar.setLeftActions(new vda(new e98(0, mediaPickerScreen)));
                neaVar.setTitleClickListener(new f98(mediaPickerScreen, i));
                neaVar.setShowDropdown(true);
                return neaVar;
            case 6:
                k77[] k77VarArr8 = MediaPickerScreen.F0;
                View view2 = new View(mediaPickerScreen.getContext());
                view2.setId(q6a.d);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, a24.X(1 * dh4.c().getDisplayMetrics().density));
                layoutParams2.gravity = 48;
                view2.setLayoutParams(layoutParams2);
                urd.B(new a3(3, null, 1), view2);
                view2.setVisibility(8);
                return view2;
            default:
                k77[] k77VarArr9 = MediaPickerScreen.F0;
                TextView textView = new TextView(mediaPickerScreen.getContext());
                textView.setText(r6a.c);
                nte.r.b(textView, yq4.b);
                textView.setGravity(17);
                urd.B(new y9(3, null, 17), textView);
                ((FrameLayout) mediaPickerScreen.D0.T0(mediaPickerScreen, MediaPickerScreen.F0[8])).addView(textView);
                return textView;
        }
    }
}
