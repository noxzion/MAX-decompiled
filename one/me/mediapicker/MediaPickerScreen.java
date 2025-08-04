package one.me.mediapicker;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.ac0;
import defpackage.adc;
import defpackage.az1;
import defpackage.ck5;
import defpackage.ez3;
import defpackage.f56;
import defpackage.f98;
import defpackage.fja;
import defpackage.g98;
import defpackage.h98;
import defpackage.hc9;
import defpackage.i98;
import defpackage.ib7;
import defpackage.j98;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.jr;
import defpackage.js5;
import defpackage.k77;
import defpackage.khb;
import defpackage.lr;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n98;
import defpackage.nea;
import defpackage.nl0;
import defpackage.ob7;
import defpackage.p23;
import defpackage.q46;
import defpackage.q6a;
import defpackage.qvc;
import defpackage.rnc;
import defpackage.rr3;
import defpackage.s16;
import defpackage.sgc;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t97;
import defpackage.udd;
import defpackage.vgc;
import defpackage.wia;
import defpackage.wx3;
import defpackage.zcc;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, d2 = {"Lone/me/mediapicker/MediaPickerScreen;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Lq46;", "galleryMode", "(Lq46;)V", "media-picker_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class MediaPickerScreen extends Widget {
    public static final /* synthetic */ k77[] F0 = {new khb(MediaPickerScreen.class, "primaryRouter", "getPrimaryRouter()Lone/me/sdk/arch/navigation/ChildSlotRouter;", 0), m4b.g(m7c.a, MediaPickerScreen.class, "galleryMode", "getGalleryMode()Lone/me/sdk/gallery/GalleryMode;", 0), new khb(MediaPickerScreen.class, "selectedAlbumRouter", "getSelectedAlbumRouter()Lone/me/sdk/arch/navigation/ChildSlotRouter;", 0), new khb(MediaPickerScreen.class, "selectedAlbumContainer", "getSelectedAlbumContainer()Lcom/bluelinelabs/conductor/ChangeHandlerFrameLayout;", 0), new hc9(MediaPickerScreen.class, "maxHeightAlbumsContent", "getMaxHeightAlbumsContent()I"), new khb(MediaPickerScreen.class, "mediaPickerContainer", "getMediaPickerContainer()Lcom/bluelinelabs/conductor/ChangeHandlerFrameLayout;", 0), new khb(MediaPickerScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0), new khb(MediaPickerScreen.class, "divider", "getDivider()Landroid/view/View;", 0), new khb(MediaPickerScreen.class, "contentContainer", "getContentContainer()Landroid/widget/FrameLayout;", 0)};
    public final nl0 A0;
    public final nl0 B0;
    public final nl0 C0;
    public final n0c D0;
    public final nl0 E0;
    public final jj7 X;
    public final t97 Y;
    public final t97 Z;
    public final sy6 a;
    public final n0c b;
    public final String c;
    public final jr o;
    public final t97 w0;
    public final n0c x0;
    public final nl0 y0;
    public final jr z0;

    public MediaPickerScreen(q46 q46Var) {
        this(jjd.j(new wia("gallery_mode_args", q46Var)));
    }

    public static final void l0(MediaPickerScreen mediaPickerScreen, boolean z) {
        nl0 nl0Var = mediaPickerScreen.E0;
        if (z) {
            ((View) nl0Var.getValue()).setVisibility(0);
        } else if (nl0Var.a()) {
            ((TextView) nl0Var.getValue()).setVisibility(8);
        }
        k77 k77Var = F0[5];
        ((az1) mediaPickerScreen.A0.getValue()).setVisibility(z ^ true ? 0 : 8);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getA() {
        return this.a;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScopeId-IluPPks, reason: from getter */
    public final String getY() {
        return this.c;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.X;
    }

    public final q46 m0() {
        k77 k77Var = F0[1];
        return (q46) this.o.a(this);
    }

    public final nea n0() {
        k77 k77Var = F0[6];
        return (nea) this.B0.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.rr3
    public final void onActivityResult(int i, int i2, Intent intent) {
        Rect rect;
        String stringExtra;
        super.onActivityResult(i, i2, intent);
        if (i == 666 && i2 == -1 && (!m0().c)) {
            ac0 ac0Var = null;
            if (intent == null) {
                udd.s(MediaPickerScreen.class.getName(), "ActAvatarCrop sent empty data", null);
                return;
            }
            RectF rectF = (RectF) ((Parcelable) fja.i(intent, "ru.ok.tamtam.extra.CROPPED_RECT", RectF.class));
            if (rectF == null || (rect = (Rect) ((Parcelable) fja.i(intent, "ru.ok.tamtam.extra.CROPPED_ABSOLUTE", Rect.class))) == null || (stringExtra = intent.getStringExtra("ru.ok.tamtam.extra.FILE_PATH")) == null) {
                return;
            }
            sgc router = getRouter();
            lr lrVar = new lr();
            lrVar.b(router);
            loop0: while (true) {
                if (!(!lrVar.isEmpty())) {
                    break;
                }
                sgc sgcVar = (sgc) lrVar.k();
                for (int iA = p23.A(sgcVar.e()); -1 < iA; iA--) {
                    rr3 rr3Var = ((vgc) sgcVar.e().get(iA)).a;
                    if (rr3Var instanceof ac0) {
                        ac0Var = rr3Var;
                        break loop0;
                    }
                    Iterator it = new adc(rr3Var.getChildRouters()).iterator();
                    while (true) {
                        ListIterator listIterator = ((zcc) it).b;
                        if (!listIterator.hasPrevious()) {
                            break;
                        } else {
                            lrVar.b((sgc) listIterator.previous());
                        }
                    }
                }
            }
            ac0 ac0Var2 = ac0Var;
            if (ac0Var2 != null) {
                ac0Var2.a(stringExtra, rectF, rect);
            }
            getRouter().C();
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(n0());
        FrameLayout frameLayout = new FrameLayout(linearLayout.getContext());
        frameLayout.setId(q6a.c);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        linearLayout.setGravity(17);
        k77[] k77VarArr = F0;
        k77 k77Var = k77VarArr[5];
        frameLayout.addView((az1) this.A0.getValue());
        k77 k77Var2 = k77VarArr[3];
        frameLayout.addView((az1) this.y0.getValue());
        k77 k77Var3 = k77VarArr[7];
        frameLayout.addView((View) this.C0.getValue());
        linearLayout.addView(frameLayout);
        return linearLayout;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        t97 t97Var = this.w0;
        t0c t0cVar = ((n98) t97Var.getValue()).A0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new g98(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((f56) this.Y.getValue()).c, getViewLifecycleOwner().R(), ob7Var), new h98(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((n98) t97Var.getValue()).z0, getViewLifecycleOwner().R(), ob7Var), new i98(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((qvc) this.Z.getValue()).o, getViewLifecycleOwner().R(), ob7Var), new j98(null, this), 5), getViewLifecycleScope());
    }

    public MediaPickerScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = sy6.d;
        this.b = childSlotRouter(q6a.b);
        this.c = "MediaPickerScreenScopeId";
        this.o = new jr(q46.class, "gallery_mode_args");
        this.X = new jj7(new ib7(20), (s16) null, 6);
        this.Y = createViewModelLazy(f56.class, new js5(20, new ib7(21)));
        this.Z = createViewModelLazy(qvc.class, new js5(21, new f98(this, 1)));
        this.w0 = createViewModelLazy(n98.class, new js5(22, new f98(this, 2)));
        this.x0 = childSlotRouter(q6a.a);
        this.y0 = binding(new f98(this, 3));
        this.z0 = new jr(Integer.class, 0, "max_height_albums_content");
        this.A0 = binding(new f98(this, 4));
        this.B0 = binding(new f98(this, 5));
        this.C0 = binding(new f98(this, 6));
        this.D0 = viewBinding(q6a.c);
        this.E0 = binding(new f98(this, 7));
    }
}
