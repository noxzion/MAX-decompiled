package defpackage;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.ExecutorService;
import one.me.chatscreen.mediabar.MediaBarWidget;
import one.me.sdk.gallery.selectalbum.SelectAlbumWidget;
import one.me.sdk.uikit.common.button.OneMeButton;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class j08 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MediaBarWidget b;

    public /* synthetic */ j08(MediaBarWidget mediaBarWidget, int i) {
        this.a = i;
        this.b = mediaBarWidget;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v32, types: [w84] */
    /* JADX WARN: Type inference failed for: r1v74 */
    @Override // defpackage.s16
    public final Object invoke() {
        int i = 7;
        int i2 = 13;
        int i3 = 12;
        ob7 ob7Var = ob7.o;
        int i4 = 3;
        jue jueVar = jue.a;
        MediaBarWidget mediaBarWidget = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = MediaBarWidget.h1;
                View frameLayout = new FrameLayout(mediaBarWidget.getContext());
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(36 * dh4.c().getDisplayMetrics().density), a24.X(5 * dh4.c().getDisplayMetrics().density));
                layoutParams.gravity = 17;
                frameLayout.setLayoutParams(layoutParams);
                frameLayout.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 40.0f));
                frameLayout.setBackgroundColor(km4.y0.r(frameLayout).getIcon().g);
                return frameLayout;
            case 1:
                k77[] k77VarArr2 = MediaBarWidget.h1;
                FrameLayout frameLayout2 = new FrameLayout(mediaBarWidget.getContext());
                frameLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, a24.X(10 * dh4.c().getDisplayMetrics().density)));
                float f = 4;
                frameLayout2.setPadding(frameLayout2.getPaddingLeft(), a24.X(dh4.c().getDisplayMetrics().density * f), frameLayout2.getPaddingRight(), a24.X(f * dh4.c().getDisplayMetrics().density));
                k77 k77Var = MediaBarWidget.h1[4];
                frameLayout2.addView((FrameLayout) mediaBarWidget.z0.getValue());
                return frameLayout2;
            case 2:
                k77[] k77VarArr3 = MediaBarWidget.h1;
                nea neaVar = new nea(mediaBarWidget.getContext(), 6);
                neaVar.setId(yob.media_bar__album_chooser);
                neaVar.setTitle(ktb.media_bar_recent);
                neaVar.setLeftActions(new wda(new l08(mediaBarWidget, 2)));
                neaVar.setTitleClickListener(new j08(mediaBarWidget, i2));
                return neaVar;
            case 3:
                k77[] k77VarArr4 = MediaBarWidget.h1;
                az1 az1Var = new az1(mediaBarWidget.getContext());
                az1Var.setId(yob.media_bar__primary_container);
                az1Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                return az1Var;
            case 4:
                k77[] k77VarArr5 = MediaBarWidget.h1;
                az1 az1Var2 = new az1(mediaBarWidget.getContext());
                az1Var2.setId(yob.media_bar__partial_media_access_container);
                az1Var2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                return az1Var2;
            case 5:
                k77[] k77VarArr6 = MediaBarWidget.h1;
                lt1 lt1Var = new lt1(mediaBarWidget.getContext());
                lt1Var.setListener(mediaBarWidget);
                ykb ykbVar = (ykb) mediaBarWidget.D0.getValue();
                ExecutorService executorServiceC = ((x4a) sl2.a.getAccessor().c(x4a.class)).c();
                if ((lt1Var.a == null ? 0 : 1) == 0) {
                    vkb vkbVar = new vkb(lt1Var.getContext());
                    vkbVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    lt1Var.a = vkbVar;
                    e3 e3Var = new e3(lt1Var);
                    vkbVar.o = ykbVar;
                    vkbVar.x0 = e3Var;
                    vkbVar.w0 = executorServiceC;
                    vkbVar.getCameraApi().setCameraListener(new gvf(23, vkbVar));
                    ez3.N(new ck5(wx3.e(ykbVar.z0, paf.a(vkbVar).R(), ob7Var), new skb(null, vkbVar), 5), xs7.A(paf.a(vkbVar)));
                    ez3.N(new ck5(wx3.e(ykbVar.y0, paf.a(vkbVar).R(), ob7Var), new tkb(null, vkbVar), 5), xs7.A(paf.a(vkbVar)));
                    ez3.N(new ck5(wx3.e(ykbVar.x0, paf.a(vkbVar).R(), ob7Var), new ukb(null, vkbVar), 5), xs7.A(paf.a(vkbVar)));
                    vkb vkbVar2 = lt1Var.a;
                    if (vkbVar2 == null) {
                        vkbVar2 = null;
                    }
                    lt1Var.addView(vkbVar2);
                    vkb vkbVar3 = lt1Var.a;
                    if (vkbVar3 == null) {
                        vkbVar3 = null;
                    }
                    vkbVar3.getCameraApi().e();
                    a24.Z(lt1Var, 300L, new d5(14, lt1Var));
                }
                ez3.N(new ck5(wx3.e(mediaBarWidget.A0().G0, mediaBarWidget.getViewLifecycleOwner().R(), ob7Var), new n08(null, lt1Var), 5), mediaBarWidget.getViewLifecycleScope());
                lt1Var.setForeground(mediaBarWidget.G0);
                return lt1Var;
            case 6:
                k77[] k77VarArr7 = MediaBarWidget.h1;
                uwc uwcVar = new uwc(mediaBarWidget.A0());
                ez3.N(new ck5(wx3.e(mediaBarWidget.A0().B0, mediaBarWidget.getViewLifecycleOwner().R(), ob7Var), new b18(null, uwcVar), 5), mediaBarWidget.getViewLifecycleScope());
                return uwcVar;
            case 7:
                k77[] k77VarArr8 = MediaBarWidget.h1;
                RecyclerView recyclerView = new RecyclerView(mediaBarWidget.getContext(), null);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                float f2 = 4;
                layoutParams2.setMargins(((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin, a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(6 * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
                recyclerView.setLayoutParams(layoutParams2);
                k6c itemAnimator = recyclerView.getItemAnimator();
                 = itemAnimator instanceof w84 ? (w84) itemAnimator : 0;
                if ( != 0) {
                    g = false;
                }
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 12.0f);
                recyclerView.setBackground(gradientDrawable);
                recyclerView.setClipToOutline(true);
                k77 k77Var2 = MediaBarWidget.h1[11];
                ((uwc) mediaBarWidget.L0.getValue()).Y = new ck3(recyclerView, i, mediaBarWidget);
                recyclerView.getContext();
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager();
                linearLayoutManager.o1(0);
                recyclerView.setLayoutManager(linearLayoutManager);
                return recyclerView;
            case 8:
                k77[] k77VarArr9 = MediaBarWidget.h1;
                ?? linearLayout = new LinearLayout(mediaBarWidget.getContext());
                linearLayout.setVerticalGravity(16);
                OneMeButton oneMeButton = new OneMeButton(linearLayout.getContext(), null);
                oneMeButton.setMode(u0a.b);
                oneMeButton.setAppearance(s0a.c);
                oneMeButton.setEndIcon(Integer.valueOf(i2a.f));
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                float f3 = 8;
                layoutParams3.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f3), ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin, a24.X(f3 * dh4.c().getDisplayMetrics().density), ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin);
                oneMeButton.setLayoutParams(layoutParams3);
                a24.Z(oneMeButton, 300L, new eu5(11, mediaBarWidget));
                linearLayout.addView(oneMeButton);
                k77 k77Var3 = MediaBarWidget.h1[12];
                linearLayout.addView((RecyclerView) mediaBarWidget.M0.getValue());
                ez3.N(new ck5(wx3.e(mediaBarWidget.A0().I0, mediaBarWidget.getViewLifecycleOwner().R(), ob7Var), new c18(null, linearLayout, mediaBarWidget), 5), mediaBarWidget.getViewLifecycleScope());
                return linearLayout;
            case 9:
                k77[] k77VarArr10 = MediaBarWidget.h1;
                jq8 jq8Var = new jq8(mediaBarWidget.getContext());
                jq8Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                jq8Var.setVisibility(8);
                jq8Var.setRightOuterIconActionState(cq8.a);
                jq8Var.setInputHint(k2a.J);
                jq8Var.c.addTextChangedListener(new ae1(new l08(mediaBarWidget, 1), i, jq8Var));
                jq8Var.setRightOuterIconTouchListener(xie.a(jq8Var.getContext(), new j08(mediaBarWidget, 10)));
                jq8Var.setLeftInnerIconTouchListener(xie.a(jq8Var.getContext(), new j08(mediaBarWidget, 11)));
                return jq8Var;
            case 10:
                k77[] k77VarArr11 = MediaBarWidget.h1;
                i08 i08VarA0 = mediaBarWidget.A0();
                k77[] k77VarArr12 = i08.M0;
                i08VarA0.t(false);
                return jueVar;
            case 11:
                k77[] k77VarArr13 = MediaBarWidget.h1;
                i08 i08VarA02 = mediaBarWidget.A0();
                k77[] k77VarArr14 = i08.M0;
                i08VarA02.z0.K(0);
                return jueVar;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                k77[] k77VarArr15 = MediaBarWidget.h1;
                return Boolean.valueOf(mediaBarWidget.A0().s());
            case 13:
                k77[] k77VarArr16 = MediaBarWidget.h1;
                if (mediaBarWidget.w0().getScrollState() == x0b.c) {
                    mediaBarWidget.y0().setVisibility(0);
                    k77[] k77VarArr17 = MediaBarWidget.h1;
                    k77 k77Var4 = k77VarArr17[18];
                    n0c n0cVar = mediaBarWidget.Z0;
                    ax2 ax2Var = (ax2) n0cVar.T0(mediaBarWidget, k77Var4);
                    if (!hhd.f(ax2Var.b(), "select_album_widget")) {
                        vgc vgcVar = new vgc(new SelectAlbumWidget(mediaBarWidget.a, null), null, null, null, false, -1);
                        vgcVar.d("select_album_widget");
                        ax2Var.a.R(vgcVar);
                    }
                    rr3 rr3VarA = ((ax2) n0cVar.T0(mediaBarWidget, k77VarArr17[18])).a();
                    SelectAlbumWidget selectAlbumWidget = rr3VarA instanceof SelectAlbumWidget ? (SelectAlbumWidget) rr3VarA : null;
                    if (selectAlbumWidget != null) {
                        selectAlbumWidget.o0();
                    }
                }
                return jueVar;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                k77[] k77VarArr18 = MediaBarWidget.h1;
                LinearLayout linearLayout2 = new LinearLayout(mediaBarWidget.getContext());
                linearLayout2.setId(yob.media_bar__draggable_container);
                linearLayout2.setOrientation(1);
                linearLayout2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                linearLayout2.setOutlineProvider(mediaBarWidget.P0);
                linearLayout2.setForeground(mediaBarWidget.Q0);
                urd.B(new jc1(i4, , i), linearLayout2);
                k77[] k77VarArr19 = MediaBarWidget.h1;
                k77 k77Var5 = k77VarArr19[5];
                linearLayout2.addView((FrameLayout) mediaBarWidget.A0.getValue());
                linearLayout2.addView(mediaBarWidget.z0());
                k77 k77Var6 = k77VarArr19[9];
                linearLayout2.addView((az1) mediaBarWidget.F0.getValue());
                FrameLayout frameLayout3 = new FrameLayout(linearLayout2.getContext());
                frameLayout3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                k77 k77Var7 = k77VarArr19[7];
                frameLayout3.addView((az1) mediaBarWidget.C0.getValue());
                frameLayout3.addView(mediaBarWidget.y0());
                linearLayout2.addView(frameLayout3);
                return linearLayout2;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return mediaBarWidget.e1;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                k77[] k77VarArr20 = MediaBarWidget.h1;
                mediaBarWidget.A0().z0.K(4);
                ek8.g(mediaBarWidget.q0(), MediaBarWidget.i1, null);
                mediaBarWidget.v0().setLeftIcon(phc.Z0);
                return jueVar;
            case LangUtils.HASH_SEED /* 17 */:
                k77[] k77VarArr21 = MediaBarWidget.h1;
                az1 az1Var3 = new az1(mediaBarWidget.getContext());
                az1Var3.setId(yob.media_bar__bottom_container);
                return az1Var3;
            case 18:
                k77[] k77VarArr22 = MediaBarWidget.h1;
                LinearLayout linearLayout3 = new LinearLayout(mediaBarWidget.getContext());
                linearLayout3.setOrientation(1);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams4.gravity = 80;
                linearLayout3.setLayoutParams(layoutParams4);
                k77[] k77VarArr23 = MediaBarWidget.h1;
                k77 k77Var8 = k77VarArr23[13];
                linearLayout3.addView((LinearLayout) mediaBarWidget.N0.getValue());
                linearLayout3.addView(mediaBarWidget.v0());
                k77 k77Var9 = k77VarArr23[16];
                linearLayout3.addView((az1) mediaBarWidget.T0.getValue());
                ek8.g(linearLayout3, MediaBarWidget.i1, null);
                urd.B(new o(3, null, 5), linearLayout3);
                linearLayout3.addOnLayoutChangeListener(new s41(i4, mediaBarWidget));
                linearLayout3.setClickable(true);
                return linearLayout3;
            case 19:
                k77[] k77VarArr24 = MediaBarWidget.h1;
                return hhd.a(mediaBarWidget.getContext());
            case 20:
                k77[] k77VarArr25 = MediaBarWidget.h1;
                return new f56(new j08(mediaBarWidget, i3));
            default:
                k77[] k77VarArr26 = MediaBarWidget.h1;
                az1 az1Var4 = new az1(mediaBarWidget.getContext());
                az1Var4.setId(j2a.y);
                az1Var4.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                az1Var4.setVisibility(8);
                return az1Var4;
        }
    }
}
