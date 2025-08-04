package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import one.me.android.OneMeApplication;
import one.me.chats.forward.ForwardPickerScreen;
import one.me.chats.picker.PickerChatController;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.inappreview.ui.FakeInAppReviewBottomSheet;
import one.me.sdk.gallery.MediaGalleryWidget;
import one.me.sdk.richvector.EnhancedVectorDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class zu4 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zu4(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        String str;
        tt6 tt6Var;
        String[] strArrNames;
        s59 s59Var = km4.y0;
        int i = 4;
        jue jueVar = jue.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                return n1g.a(((n3a) ((pae) ((t97) obj2).getValue())).b().limitedParallelism(2, "emoji_sprite_loader").plus(new qj((bv4) obj)));
            case 1:
                wv4 wv4Var = (wv4) obj;
                return new bv4(wv4Var.d, wv4Var.a, (t97) obj2);
            case 2:
                Context context = (Context) obj2;
                int i2 = mze.a;
                try {
                    str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                } catch (PackageManager.NameNotFoundException unused) {
                    str = "?";
                }
                String str2 = Build.VERSION.RELEASE;
                StringBuilder sb = new StringBuilder(me4.e(me4.e(47, str), str2));
                sb.append("ExoPlayer/");
                sb.append(str);
                sb.append(" (Linux;Android ");
                sb.append(str2);
                sb.append(") ExoPlayerLib/2.17.1");
                return new i64(context, sb.toString(), (f54) ((f35) obj).b.getValue());
            case 3:
                gv0 gv0Var = new gv0();
                gv0Var.a = (av0) ((t97) obj2).getValue();
                gv0Var.d = (nz3) ((g35) obj).a.getValue();
                gv0Var.e = 2;
                return gv0Var;
            case 4:
                ((u16) obj2).invoke(Long.valueOf(((y75) obj).a));
                return jueVar;
            case 5:
                u16 u16Var = ((a85) obj2).K0;
                if (u16Var != null) {
                    u16Var.invoke(Long.valueOf(((y75) obj).a));
                }
                return jueVar;
            case 6:
                FakeInAppReviewBottomSheet fakeInAppReviewBottomSheet = (FakeInAppReviewBottomSheet) obj;
                ((FrameLayout) obj2).removeCallbacks(fakeInAppReviewBottomSheet.J0);
                if (fakeInAppReviewBottomSheet.K0 && (tt6Var = (tt6) pt6.a.getAccessor().e()) != null) {
                    tt6Var.b(4);
                }
                return jueVar;
            case 7:
                ud5 ud5Var = (ud5) obj;
                zd5 zd5Var = new zd5((Context) obj2, ud5Var.c);
                zd5Var.setCallback(ud5Var);
                return zd5Var;
            case 8:
                ue5 ue5Var = (ue5) obj2;
                return new ye5(ue5Var.c, ue5Var.b, (we5) obj);
            case 9:
                ((qt5) obj2).Y.i.remove((ot5) obj);
                return jueVar;
            case 10:
                k77[] k77VarArr = ForwardPickerScreen.M0;
                ForwardPickerScreen forwardPickerScreen = (ForwardPickerScreen) obj2;
                ((pv5) forwardPickerScreen.u0().c).r.K(4);
                ek8.g((View) obj, ForwardPickerScreen.N0, null);
                forwardPickerScreen.x0().setLeftIcon(phc.Z0);
                return jueVar;
            case 11:
                k77[] k77VarArr2 = ForwardPickerScreen.M0;
                ForwardPickerScreen forwardPickerScreen2 = (ForwardPickerScreen) obj2;
                ((pv5) forwardPickerScreen2.u0().c).h(((jq8) obj).getText(), (Set) forwardPickerScreen2.u0().Z.a.getValue(), forwardPickerScreen2.A0());
                return jueVar;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                r57 r57Var = (r57) obj;
                syc sycVar = (syc) obj2;
                boolean z = r57Var.a.m && hhd.f(sycVar.e(), xyc.g);
                bm3.x(r57Var, sycVar);
                int iF = sycVar.f();
                for (int i3 = 0; i3 < iF; i3++) {
                    List listH = sycVar.h(i3);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : listH) {
                        if (obj3 instanceof f67) {
                            arrayList.add(obj3);
                        }
                    }
                    f67 f67Var = (f67) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (f67Var != null && (strArrNames = f67Var.names()) != null) {
                        for (String lowerCase : strArrNames) {
                            if (z) {
                                lowerCase = lowerCase.toLowerCase(Locale.ROOT);
                            }
                            bm3.d(linkedHashMap, sycVar, lowerCase, i3);
                        }
                    }
                    String lowerCase2 = z ? sycVar.g(i3).toLowerCase(Locale.ROOT) : null;
                    if (lowerCase2 != null) {
                        bm3.d(linkedHashMap, sycVar, lowerCase2, i3);
                    }
                }
                return linkedHashMap.isEmpty() ? iw4.a : linkedHashMap;
            case 13:
                k77[] k77VarArr3 = MediaGalleryWidget.Z;
                qj qjVar = new qj(nqc.a.i());
                t97 t97VarB = rna.a.b();
                e58 e58Var = e58.a;
                gl7 gl7Var = (gl7) e58Var.getAccessor().c(gl7.class);
                t97 t97Var = mqc.a;
                Object objE = ek8.E((Bundle) obj2, "arg_gallery_mode", q46.class);
                if (objE == null) {
                    throw new IllegalArgumentException(wn6.i("No value passed for key arg_gallery_mode of type ", q46.class.getSimpleName(), " in bundle").toString());
                }
                MediaGalleryWidget mediaGalleryWidget = (MediaGalleryWidget) obj;
                return new m66((q46) ((Parcelable) objE), mediaGalleryWidget.getContext(), qjVar, (wk7) e58Var.getAccessor().c(wk7.class), gl7Var, t97VarB, e58Var.getAccessor().d(xzc.class), mediaGalleryWidget.m0());
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                d87 d87Var = (d87) ((z68) obj2).d.invoke();
                if (d87Var != null) {
                    d87Var.N();
                }
                ((s16) obj).invoke();
                return jueVar;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                ImageView imageView = new ImageView((Context) obj2);
                imageView.setId(qhc.T);
                float f = 28;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                layoutParams.gravity = 80;
                jq8 jq8Var = (jq8) obj;
                layoutParams.setMargins(((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, jq8Var.a);
                imageView.setLayoutParams(layoutParams);
                imageView.setImageResource(jq8Var.o);
                imageView.setImageTintList(ColorStateList.valueOf(s59Var.r(imageView).a().d().c.c));
                return imageView;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                zz8 zz8Var = (zz8) obj;
                return new x99((t97) obj2, zz8Var.a, zz8Var.Y, zz8Var.s1, new zv(2, zz8Var, zz8.class, "onMessageAction", "onMessageAction(Ljava/util/List;I)V", 0, 28));
            case LangUtils.HASH_SEED /* 17 */:
                bx8.c.getClass();
                taf.o(((zz8) obj2).B1, new a34(":call-join-preview?link=".concat(((je7) ((ne7) obj)).a)));
                return jueVar;
            case 18:
                return new zb0(((q49) obj).b, (t97) obj2);
            case 19:
                return new vk9((ou3) ((yk9) obj).a.getValue(), (t97) obj2);
            case 20:
                wy9 wy9Var = (wy9) obj2;
                String str3 = ((OneMeApplication) obj).Y;
                try {
                    joe.a(wy9Var);
                    udd.q(str3, "Tracer init success!");
                } catch (Throwable th) {
                    udd.s(str3 + "/Tracer", "failed when init", th);
                }
                return jueVar;
            case 21:
                return new x1a((t97) obj2, ((kd8) obj).o);
            case 22:
                EnhancedVectorDrawable enhancedVectorDrawable = new EnhancedVectorDrawable((Context) obj2, mnb.ic_cancel_filled_24);
                s59Var.r((x2a) obj);
                xs7.P(enhancedVectorDrawable, "circle_background", -1);
                return enhancedVectorDrawable;
            case 23:
                int i4 = i4a.f;
                ((i4a) obj2).a().e.remove((g4a) obj);
                return jueVar;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                StringBuilder sbN = me4.n(mg5.g(((mg5) ((i6a) obj2).b.b.getValue()).c(), "logs").getAbsolutePath(), File.separator);
                sbN.append(((e6a) obj).a);
                return sbN.toString();
            case 25:
                iba ibaVar = (iba) ((k40) obj2).Y;
                if (ibaVar != null) {
                    ibaVar.J((jba) obj);
                }
                return jueVar;
            case 26:
                f4a f4aVar = new f4a((Context) obj2);
                f4aVar.setId(qhc.z0);
                int iT = hr1.t(((gda) obj).getTabItem().c);
                e4a e4aVar = e4a.a;
                if (iT != 0) {
                    if (iT == 1) {
                        e4aVar = e4a.b;
                    } else if (iT != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                f4aVar.setAppearance(e4aVar);
                return f4aVar;
            case 27:
                TextView textView = new TextView((Context) obj2);
                nte.o.b(textView, yq4.b);
                textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                float f2 = 12;
                float f3 = 4;
                textView.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(f3 * dh4.c().getDisplayMetrics().density));
                ((mda) obj).addView(textView);
                return textView;
            case 28:
                ((pea) obj2).a();
                ((s16) obj).invoke();
                return jueVar;
            default:
                k77[] k77VarArr4 = PickerChatController.F0;
                bua buaVar = new bua();
                PickerChatController pickerChatController = (PickerChatController) obj2;
                Context applicationContext = pickerChatController.getContext().getApplicationContext();
                qga qgaVar = new qga(i);
                tp2 tp2Var = tp2.a;
                qr2 qr2Var = new qr2(applicationContext, qgaVar, tp2Var.getAccessor().d(f03.class), tp2Var.getAccessor().d(xzc.class), tp2Var.getAccessor().d(jb5.class), tp2Var.getAccessor().d(q2b.class), tp2Var.getAccessor().d(ho2.class), tp2Var.getAccessor().d(go2.class));
                Bundle bundle = (Bundle) obj;
                Intent intent = (Intent) bundle.getParcelable("ru.ok.tamtam.extra.DATA");
                b9 b9VarS = intent != null ? new ydc((Context) tp2Var.getAccessor().c(Context.class), (g15) tp2Var.getAccessor().c(g15.class), (bf5) tp2Var.getAccessor().c(bf5.class), 14).s(intent) : null;
                long[] longArray = bundle.getLongArray("ru.ok.tamtam.extra.MESSAGES");
                Set setH0 = longArray != null ? cs.h0(longArray) : null;
                Set set = setH0 == null ? qw4.a : setH0;
                k77 k77Var = PickerChatController.F0[1];
                Set setH02 = cs.h0((long[]) pickerChatController.c.a(pickerChatController));
                r7e r7eVarD = tp2Var.getAccessor().d(bv2.class);
                tp2Var.getAccessor().d(ap3.class);
                return new xra(set, setH02, b9VarS, r7eVarD, tp2Var.d(), buaVar, tp2Var.getAccessor().d(vs7.class), qr2Var, tp2Var.getAccessor().d(kbd.class));
        }
    }

    public /* synthetic */ zu4(Object obj, t97 t97Var, int i) {
        this.a = i;
        this.c = obj;
        this.b = t97Var;
    }
}
