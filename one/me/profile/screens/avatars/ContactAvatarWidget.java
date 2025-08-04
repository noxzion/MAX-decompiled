package one.me.profile.screens.avatars;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.a06;
import defpackage.bg3;
import defpackage.cg3;
import defpackage.dg3;
import defpackage.er6;
import defpackage.fr6;
import defpackage.g33;
import defpackage.hw4;
import defpackage.jjd;
import defpackage.jlc;
import defpackage.jr;
import defpackage.js;
import defpackage.k77;
import defpackage.khb;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nv6;
import defpackage.q23;
import defpackage.qda;
import defpackage.spb;
import defpackage.tr6;
import defpackage.u10;
import defpackage.wia;
import defpackage.wn6;
import defpackage.ywa;
import defpackage.z66;
import defpackage.zhc;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.zoom.ZoomableDraweeView;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0004\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0004\u0010\u000e¨\u0006\u0010"}, d2 = {"Lone/me/profile/screens/avatars/ContactAvatarWidget;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "id", "", "", "urls", "(JLjava/util/List;)V", "Lbg3;", "model", "(Lbg3;)V", "dg3", "profile_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ContactAvatarWidget extends Widget {
    public static final /* synthetic */ k77[] X;
    public final qda a;
    public final jr b;
    public final jr c;
    public final n0c o;

    static {
        khb khbVar = new khb(ContactAvatarWidget.class, "imageId", "getImageId()J", 0);
        n7c n7cVar = m7c.a;
        X = new k77[]{khbVar, wn6.e(n7cVar, ContactAvatarWidget.class, "imageUrls", "getImageUrls()Ljava/util/List;", 0), wn6.f(ContactAvatarWidget.class, "imageView", "getImageView()Lone/me/sdk/zoom/ZoomableDraweeView;", 0, n7cVar)};
    }

    public ContactAvatarWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = qda.a;
        this.b = new jr(Long.class, 0L, "extra.id");
        this.c = new jr(List.class, hw4.a, "extra.urls");
        this.o = viewBinding(spb.profile_contact_avatars_image_view);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        int i = spb.profile_contact_avatars_image_view;
        ZoomableDraweeView zoomableDraweeView = new ZoomableDraweeView(frameLayout.getContext());
        zoomableDraweeView.setId(i);
        zoomableDraweeView.setAdjustViewBounds(true);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        zoomableDraweeView.setLayoutParams(layoutParams);
        frameLayout.addView(zoomableDraweeView);
        return frameLayout;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        Object parentController = getParentController();
        dg3 dg3Var = parentController instanceof dg3 ? (dg3) parentController : null;
        k77[] k77VarArr = X;
        ZoomableDraweeView zoomableDraweeView = (ZoomableDraweeView) this.o.T0(this, k77VarArr[2]);
        this.a.getClass();
        z66 z66Var = new z66(zoomableDraweeView.getResources());
        z66Var.l = jlc.j;
        z66Var.j = new u10(zoomableDraweeView.getContext(), 0);
        Context context = zoomableDraweeView.getContext();
        int i = zhc.v;
        z66Var.f = js.q(i, -855638017, context);
        z66Var.h = js.q(i, -855638017, zoomableDraweeView.getContext());
        z66Var.b = 0;
        zoomableDraweeView.setHierarchy(z66Var.a());
        zoomableDraweeView.setZoomEnabled(true);
        zoomableDraweeView.setOnTouchListener(new cg3(new GestureDetector(zoomableDraweeView.getContext(), new g33(dg3Var, 1, this)), 0));
        k77 k77Var = k77VarArr[1];
        List<String> list = (List) this.c.a(this);
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        for (String str : list) {
            tr6 tr6VarB = tr6.b(str);
            if (tr6VarB == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            fr6 fr6VarU = a06.u();
            fr6VarU.getClass();
            arrayList.add(new er6(fr6VarU, tr6VarB, str));
        }
        ywa ywaVar = a06.a.get();
        ywaVar.g = new nv6(arrayList, false);
        ywaVar.i = true;
        ywaVar.l = zoomableDraweeView.getController();
        zoomableDraweeView.setController(ywaVar.a());
    }

    public ContactAvatarWidget(long j, List<String> list) {
        this(jjd.j(new wia("extra.id", Long.valueOf(j)), new wia("extra.urls", list)));
    }

    public ContactAvatarWidget(bg3 bg3Var) {
        this(bg3Var.a, bg3Var.b);
    }
}
