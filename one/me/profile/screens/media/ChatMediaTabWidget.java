package one.me.profile.screens.media;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import defpackage.az1;
import defpackage.ck5;
import defpackage.ee2;
import defpackage.ez3;
import defpackage.fe2;
import defpackage.hda;
import defpackage.he2;
import defpackage.i6b;
import defpackage.ie2;
import defpackage.ik5;
import defpackage.j8a;
import defpackage.j9;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.k77;
import defpackage.khb;
import defpackage.m7c;
import defpackage.mnc;
import defpackage.mv4;
import defpackage.n06;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nea;
import defpackage.nl0;
import defpackage.ob7;
import defpackage.rd2;
import defpackage.rnc;
import defpackage.s;
import defpackage.s16;
import defpackage.sgc;
import defpackage.sy6;
import defpackage.t97;
import defpackage.ur3;
import defpackage.vz0;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x87;
import defpackage.xg9;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import one.me.pinbars.PinBarsWidget;
import one.me.profile.screens.media.ChatMediaTabWidget;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, d2 = {"Lone/me/profile/screens/media/ChatMediaTabWidget;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "id", "(J)V", "profile_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ChatMediaTabWidget extends Widget {
    public static final /* synthetic */ k77[] A0;
    public final nl0 X;
    public final nl0 Y;
    public final n0c Z;
    public final jj7 a;
    public final sy6 b;
    public final t97 c;
    public final t97 o;
    public final nl0 w0;
    public ur3 x0;
    public final mv4 y0;
    public final rd2 z0;

    static {
        khb khbVar = new khb(ChatMediaTabWidget.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0);
        n7c n7cVar = m7c.a;
        A0 = new k77[]{khbVar, wn6.e(n7cVar, ChatMediaTabWidget.class, "mediaTabs", "getMediaTabs()Lone/me/common/tablayout/OneMeTabLayout;", 0), wn6.f(ChatMediaTabWidget.class, "pinbarsContainer", "getPinbarsContainer()Landroid/view/ViewGroup;", 0, n7cVar), wn6.f(ChatMediaTabWidget.class, "mediaViewPager", "getMediaViewPager()Landroidx/viewpager2/widget/ViewPager2;", 0, n7cVar)};
    }

    public ChatMediaTabWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jj7(new vz0(0, this, ChatMediaTabWidget.class, "getCurrentScreen", "getCurrentScreen()Lone/me/sdk/statistics/screen/Screen;", 0, 6), (s16) null, 6);
        this.b = sy6.d;
        this.c = i6b.a.getAccessor().d(xg9.class);
        this.o = createViewModelLazy(ee2.class, new s(26, new fe2(bundle, 0)));
        final int i = 0;
        this.X = binding(new s16(this) { // from class: ge2
            public final /* synthetic */ ChatMediaTabWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i2 = 2;
                ChatMediaTabWidget chatMediaTabWidget = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = ChatMediaTabWidget.A0;
                        nea neaVar = new nea(chatMediaTabWidget.getContext(), 6);
                        neaVar.setId(j8a.o0);
                        neaVar.setForm(fea.a);
                        neaVar.setLeftActions(new vda(new hd1(15)));
                        return neaVar;
                    case 1:
                        k77[] k77VarArr2 = ChatMediaTabWidget.A0;
                        hda hdaVar = new hda(chatMediaTabWidget.getContext(), null);
                        hdaVar.setId(j8a.k0);
                        hdaVar.setTabMode(0);
                        hdaVar.setTabGravity(2);
                        return hdaVar;
                    default:
                        k77[] k77VarArr3 = ChatMediaTabWidget.A0;
                        ViewPager2 viewPager2 = new ViewPager2(chatMediaTabWidget.getContext());
                        viewPager2.setId(j8a.m0);
                        viewPager2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        viewPager2.setOffscreenPageLimit(3);
                        viewPager2.b(new hg0(i2, chatMediaTabWidget));
                        swb.r(viewPager2);
                        return viewPager2;
                }
            }
        });
        final int i2 = 1;
        this.Y = binding(new s16(this) { // from class: ge2
            public final /* synthetic */ ChatMediaTabWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i22 = 2;
                ChatMediaTabWidget chatMediaTabWidget = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = ChatMediaTabWidget.A0;
                        nea neaVar = new nea(chatMediaTabWidget.getContext(), 6);
                        neaVar.setId(j8a.o0);
                        neaVar.setForm(fea.a);
                        neaVar.setLeftActions(new vda(new hd1(15)));
                        return neaVar;
                    case 1:
                        k77[] k77VarArr2 = ChatMediaTabWidget.A0;
                        hda hdaVar = new hda(chatMediaTabWidget.getContext(), null);
                        hdaVar.setId(j8a.k0);
                        hdaVar.setTabMode(0);
                        hdaVar.setTabGravity(2);
                        return hdaVar;
                    default:
                        k77[] k77VarArr3 = ChatMediaTabWidget.A0;
                        ViewPager2 viewPager2 = new ViewPager2(chatMediaTabWidget.getContext());
                        viewPager2.setId(j8a.m0);
                        viewPager2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        viewPager2.setOffscreenPageLimit(3);
                        viewPager2.b(new hg0(i22, chatMediaTabWidget));
                        swb.r(viewPager2);
                        return viewPager2;
                }
            }
        });
        this.Z = viewBinding(j8a.n0);
        final int i3 = 2;
        this.w0 = binding(new s16(this) { // from class: ge2
            public final /* synthetic */ ChatMediaTabWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i22 = 2;
                ChatMediaTabWidget chatMediaTabWidget = this.b;
                switch (i3) {
                    case 0:
                        k77[] k77VarArr = ChatMediaTabWidget.A0;
                        nea neaVar = new nea(chatMediaTabWidget.getContext(), 6);
                        neaVar.setId(j8a.o0);
                        neaVar.setForm(fea.a);
                        neaVar.setLeftActions(new vda(new hd1(15)));
                        return neaVar;
                    case 1:
                        k77[] k77VarArr2 = ChatMediaTabWidget.A0;
                        hda hdaVar = new hda(chatMediaTabWidget.getContext(), null);
                        hdaVar.setId(j8a.k0);
                        hdaVar.setTabMode(0);
                        hdaVar.setTabGravity(2);
                        return hdaVar;
                    default:
                        k77[] k77VarArr3 = ChatMediaTabWidget.A0;
                        ViewPager2 viewPager2 = new ViewPager2(chatMediaTabWidget.getContext());
                        viewPager2.setId(j8a.m0);
                        viewPager2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        viewPager2.setOffscreenPageLimit(3);
                        viewPager2.b(new hg0(i22, chatMediaTabWidget));
                        swb.r(viewPager2);
                        return viewPager2;
                }
            }
        });
        this.y0 = new mv4(8);
        this.z0 = new rd2(this, bundle.getLong("chat_id"));
    }

    public static final mnc l0(ChatMediaTabWidget chatMediaTabWidget) {
        chatMediaTabWidget.getClass();
        int iOrdinal = ((ie2) ie2.o.get(chatMediaTabWidget.m0().getCurrentItem())).ordinal();
        mnc mncVar = mnc.CHAT_ATTACHMENTS_MEDIA;
        if (iOrdinal == 0) {
            return mncVar;
        }
        if (iOrdinal == 1) {
            return mnc.CHAT_ATTACHMENTS_FILES;
        }
        if (iOrdinal == 2) {
            return mnc.CHAT_ATTACHMENTS_LINKS;
        }
        if (iOrdinal == 3) {
            return mncVar;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getO() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.a;
    }

    public final ViewPager2 m0() {
        k77 k77Var = A0[3];
        return (ViewPager2) this.w0.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(layoutInflater.getContext());
        linearLayout.setId(j8a.l0);
        linearLayout.setOrientation(1);
        k77[] k77VarArr = A0;
        k77 k77Var = k77VarArr[0];
        linearLayout.addView((nea) this.X.getValue());
        k77 k77Var2 = k77VarArr[1];
        linearLayout.addView((hda) this.Y.getValue());
        az1 az1VarB = x87.b(linearLayout.getContext());
        az1VarB.setId(j8a.n0);
        linearLayout.addView(az1VarB);
        linearLayout.addView(m0());
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        ur3 ur3Var = this.x0;
        if (ur3Var != null) {
            ur3Var.c();
        }
        this.x0 = null;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        ViewPager2 viewPager2M0 = m0();
        rd2 rd2Var = this.z0;
        viewPager2M0.setAdapter(rd2Var);
        k77[] k77VarArr = A0;
        int i = 1;
        k77 k77Var = k77VarArr[1];
        hda hdaVar = (hda) this.Y.getValue();
        ViewPager2 viewPager2M02 = m0();
        mv4 mv4Var = this.y0;
        mv4Var.getClass();
        ur3 ur3Var = new ur3(hdaVar, viewPager2M02, new j9(hdaVar, mv4Var));
        ur3Var.a();
        this.x0 = ur3Var;
        Bundle bundle = null;
        byte b = 0;
        ez3.N(new ck5(wx3.e(new ik5(((ee2) this.o.getValue()).c, 2), getViewLifecycleOwner().R(), ob7.o), new he2(null, this), 5), getViewLifecycleScope());
        ViewPager2 viewPager2M03 = m0();
        View childAt = viewPager2M03.getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
            recyclerView.setHasFixedSize(true);
        }
        viewPager2M03.e(0, false);
        if (rd2Var.C0.size() > 0) {
            viewPager2M03.measure(View.MeasureSpec.makeMeasureSpec(viewPager2M03.getContext().getResources().getDisplayMetrics().widthPixels, 1073741824), View.MeasureSpec.makeMeasureSpec(viewPager2M03.getContext().getResources().getDisplayMetrics().heightPixels, 1073741824));
        }
        sgc childRouter = getChildRouter((ViewGroup) this.Z.T0(this, k77VarArr[2]));
        childRouter.e = 1;
        childRouter.Q(false);
        if (childRouter.n()) {
            return;
        }
        PinBarsWidget pinBarsWidget = new PinBarsWidget(bundle, i, b == true ? 1 : 0);
        pinBarsWidget.setRetainViewMode(getRetainViewMode());
        childRouter.R(n06.f(pinBarsWidget, null, null));
    }

    public ChatMediaTabWidget(long j) {
        this(jjd.j(new wia("chat_id", Long.valueOf(j))));
    }
}
