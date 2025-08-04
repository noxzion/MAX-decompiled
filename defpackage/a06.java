package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.BlurMaskFilter;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Spannable;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;
import one.me.android.root.RootController;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes.dex */
public abstract class a06 {
    public static zwa a = null;
    public static volatile boolean b = false;
    public static final float[] c = new float[0];
    public static final long[] d = {-9187201950435737345L, -1};
    public static final long[] e = new long[0];
    public static final Object[] f = new Object[0];
    public static final gf6 g = new gf6(18);
    public static Handler h;

    public static final void C(Continuation continuation) {
        qu3 callerFrame;
        boolean z = v14.a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = u14.a;
        u14 u14Var = v14.c;
        if (atomicIntegerFieldUpdater.get(u14Var) > 0) {
            if (v14.a && continuation.getContext() == bw4.a) {
                return;
            }
            if (!"RUNNING".equals("RUNNING")) {
                callerFrame = continuation instanceof qu3 ? (qu3) continuation : null;
                if (callerFrame != null) {
                    do {
                        callerFrame = callerFrame.getCallerFrame();
                    } while (callerFrame != null);
                    return;
                }
                return;
            }
            callerFrame = continuation instanceof qu3 ? (qu3) continuation : null;
            if (callerFrame != null && atomicIntegerFieldUpdater.get(u14Var) > 0) {
                hr1.r(v14.b.remove(callerFrame));
                do {
                    callerFrame = callerFrame.getCallerFrame();
                } while (callerFrame != null);
            }
        }
    }

    public static final void D(CharSequence charSequence) {
        Object[] spans = null;
        Spannable spannable = charSequence instanceof Spannable ? (Spannable) charSequence : null;
        if (spannable != null) {
            try {
                spans = spannable.getSpans(0, spannable.length(), sj.class);
            } catch (Throwable unused) {
            }
            sj[] sjVarArr = (sj[]) spans;
            if (sjVarArr != null) {
                for (sj sjVar : sjVarArr) {
                    mt0.C(spannable, ite.class, spannable.getSpanStart(sjVar), spannable.getSpanEnd(sjVar));
                }
            }
        }
    }

    public static void E(Context context, int i) {
        H(0, context, context.getString(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void F(android.app.Activity r12, defpackage.fca r13) {
        /*
            o2a r0 = defpackage.o2a.a
            y3a r0 = r0.o()
            ygc r0 = r0.f()
            sgc r0 = r0.C()
            java.util.ArrayList r0 = r0.e()
            java.lang.Object r0 = defpackage.o23.X(r0)
            vgc r0 = (defpackage.vgc) r0
            r1 = 0
            if (r0 == 0) goto L1e
            rr3 r0 = r0.a
            goto L1f
        L1e:
            r0 = r1
        L1f:
            boolean r2 = r0 instanceof one.me.sdk.arch.Widget
            if (r2 == 0) goto L26
            one.me.sdk.arch.Widget r0 = (one.me.sdk.arch.Widget) r0
            goto L27
        L26:
            r0 = r1
        L27:
            if (r0 == 0) goto L95
            java.lang.Class r12 = r12.getClass()
            java.lang.String r12 = r12.getName()
            java.lang.String r2 = "detect snackbar"
            defpackage.udd.q(r12, r2)
            pba r12 = r13.X
            int r2 = r12.a
            r3 = 0
            r4 = 2
            if (r2 != r4) goto L40
            r2 = 1
            goto L41
        L40:
            r2 = r3
        L41:
            if (r2 == 0) goto L74
            r2 = r0
        L44:
            rr3 r4 = r2.getParentController()
            if (r4 == 0) goto L4f
            rr3 r2 = r2.getParentController()
            goto L44
        L4f:
            android.view.View r2 = r2.getView()
            if (r2 == 0) goto L5a
            android.view.ViewParent r2 = r2.getParent()
            goto L5b
        L5a:
            r2 = r1
        L5b:
            boolean r4 = r2 instanceof android.view.View
            if (r4 == 0) goto L62
            android.view.View r2 = (android.view.View) r2
            goto L63
        L62:
            r2 = r1
        L63:
            if (r2 == 0) goto L6d
            int r1 = defpackage.k6a.a
            android.view.View r1 = r2.findViewById(r1)
            n0a r1 = (defpackage.n0a) r1
        L6d:
            if (r1 == 0) goto L74
            int r1 = r1.getHeight()
            goto L75
        L74:
            r1 = r3
        L75:
            hba r2 = new hba
            r2.<init>(r0)
            pba r9 = new pba
            int r12 = r12.c
            int r1 = r1 + r12
            r12 = 3
            r9.<init>(r3, r1, r12)
            r8 = 0
            r10 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r11 = 47
            r4 = r13
            fca r12 = defpackage.fca.a(r4, r5, r6, r7, r8, r9, r10, r11)
            r2.b = r12
            r2.j()
            goto La2
        L95:
            java.lang.Class r12 = r12.getClass()
            java.lang.String r12 = r12.getName()
            java.lang.String r13 = "widget is null for snackbar"
            defpackage.udd.U(r12, r13)
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a06.F(android.app.Activity, fca):void");
    }

    public static final void G(Activity activity, Intent intent) {
        Object kccVar;
        fca fcaVar;
        if (intent == null) {
            intent = activity.getIntent();
        }
        try {
            kccVar = (fca) fja.i(intent, "snackbar", fca.class);
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            udd.S(activity.getClass().getName(), "showSnackbarIfNeeded fail", thA);
        }
        if (!(!(kccVar instanceof kcc)) || (fcaVar = (fca) kccVar) == null) {
            return;
        }
        F(activity, fcaVar);
    }

    public static void H(int i, Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            Toast.makeText(context, str, i).show();
            return;
        }
        if (h == null) {
            h = new Handler(Looper.getMainLooper());
        }
        h.post(new wg1(context, str, i, 16));
    }

    public static final yuf I(r57 r57Var, syc sycVar) {
        d8 d8VarE = sycVar.e();
        if (d8VarE instanceof d0b) {
            return yuf.Y;
        }
        if (hhd.f(d8VarE, t0e.g)) {
            return yuf.o;
        }
        if (!hhd.f(d8VarE, t0e.h)) {
            return yuf.c;
        }
        syc sycVarI = i(sycVar.i(0), r57Var.b);
        d8 d8VarE2 = sycVarI.e();
        if ((d8VarE2 instanceof r3b) || hhd.f(d8VarE2, xyc.g)) {
            return yuf.X;
        }
        if (r57Var.a.d) {
            return yuf.o;
        }
        throw gp0.a(sycVarI);
    }

    public static final Set J(String str) {
        if (str.length() == 0) {
            return null;
        }
        int iA0 = h0e.a0(str, ",", 0, false, 4);
        if (iA0 == -1) {
            return Collections.singleton(str);
        }
        bs bsVar = new bs(10);
        int i = 0;
        do {
            bsVar.add(str.substring(i, iA0));
            i = iA0 + 1;
            iA0 = h0e.a0(str, ",", i, false, 4);
        } while (iA0 != -1);
        bsVar.add(str.substring(i, str.length()));
        return bsVar;
    }

    public static void K(mm mmVar, pc7 pc7Var) {
        ob7 ob7Var = pc7Var.d;
        if (ob7Var == ob7.b || ob7Var.a(ob7.o)) {
            mmVar.g();
        } else {
            pc7Var.a(new z84(pc7Var, 3, mmVar));
        }
    }

    public static Object a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static void b(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(defpackage.sie r4, defpackage.k26 r5, java.lang.Throwable r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof defpackage.el5
            if (r0 == 0) goto L13
            r0 = r7
            el5 r0 = (defpackage.el5) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            el5 r0 = new el5
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Throwable r6 = r0.o
            defpackage.wx3.H(r7)     // Catch: java.lang.Throwable -> L29
            goto L41
        L29:
            r4 = move-exception
            goto L44
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            defpackage.wx3.H(r7)
            r0.o = r6     // Catch: java.lang.Throwable -> L29
            r0.Y = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r5.invoke(r4, r6, r0)     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L41
            goto L43
        L41:
            jue r1 = defpackage.jue.a
        L43:
            return r1
        L44:
            if (r6 == 0) goto L4b
            if (r6 == r4) goto L4b
            defpackage.jjd.d(r4, r6)
        L4b:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a06.c(sie, k26, java.lang.Throwable, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final ShapeDrawable d(int i) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(i);
        shapeDrawable.getPaint().setAntiAlias(true);
        shapeDrawable.getPaint().setMaskFilter(new BlurMaskFilter(1000.0f, BlurMaskFilter.Blur.NORMAL));
        return shapeDrawable;
    }

    public static final void e(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("?");
            if (i2 < i - 1) {
                sb.append(",");
            }
        }
    }

    public static void f(Spannable spannable, ArrayList arrayList, fj fjVar) {
        ((ci) fjVar.a.get()).getClass();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            hr1.r(it.next());
            throw null;
        }
    }

    public static String g(int i, int i2, String str) {
        if (i < 0) {
            return n06.x("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return n06.x("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException(wn6.h(i2, "negative size: "));
    }

    public static final void h(RootController rootController) {
        if (rootController.C().n()) {
            return;
        }
        h0a h0aVar = (h0a) o2a.a.getAccessor().c(h0a.class);
        if (h0aVar.a()) {
            h0aVar.b();
            return;
        }
        d34 d34VarP1 = js7.c.P1();
        bs7.b.getClass();
        d34VarP1.b(k34.a(bs7.e.a), null);
    }

    public static final syc i(syc sycVar, hk9 hk9Var) {
        if (!hhd.f(sycVar.e(), xyc.f)) {
            return sycVar.isInline() ? i(sycVar.i(0), hk9Var) : sycVar;
        }
        iu7.u(sycVar);
        return sycVar;
    }

    public static void j(long j, String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(n06.x(str, Long.valueOf(j)));
        }
    }

    public static void k(int i, int i2) {
        String strX;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strX = n06.x("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    throw new IllegalArgumentException(wn6.h(i2, "negative size: "));
                }
                strX = n06.x("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strX);
        }
    }

    public static void l(long j, String str) {
        if (j >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j + ") must be >= 0");
    }

    public static void m(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void n(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(g(i, i2, "index"));
        }
    }

    public static void o(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? g(i, i3, "start index") : (i2 < 0 || i2 > i3) ? g(i2, i3, "end index") : n06.x("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static bf3 p(ConstraintLayout constraintLayout) {
        bf3 bf3Var = new bf3();
        bf3Var.c(constraintLayout);
        return bf3Var;
    }

    public static void q(long j, ija ijaVar, bpe[] bpeVarArr) {
        int i;
        while (true) {
            if (ijaVar.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (ijaVar.a() == 0) {
                    i = -1;
                    break;
                }
                int iU = ijaVar.u();
                i2 += iU;
                if (iU != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (ijaVar.a() == 0) {
                    i3 = -1;
                    break;
                }
                int iU2 = ijaVar.u();
                i3 += iU2;
                if (iU2 != 255) {
                    break;
                }
            }
            int i4 = ijaVar.b + i3;
            if (i3 == -1 || i3 > ijaVar.a()) {
                ez3.j0("Skipping remainder of malformed SEI NAL unit.");
                i4 = ijaVar.c;
            } else if (i == 4 && i3 >= 8) {
                int iU3 = ijaVar.u();
                int iA = ijaVar.A();
                int iG = iA == 49 ? ijaVar.g() : 0;
                int iU4 = ijaVar.u();
                if (iA == 47) {
                    ijaVar.H(1);
                }
                boolean z = iU3 == 181 && (iA == 49 || iA == 47) && iU4 == 3;
                if (iA == 49) {
                    z &= iG == 1195456820;
                }
                if (z) {
                    r(j, ijaVar, bpeVarArr);
                }
            }
            ijaVar.G(i4);
        }
    }

    public static void r(long j, ija ijaVar, bpe[] bpeVarArr) {
        int iU = ijaVar.u();
        if ((iU & 64) != 0) {
            ijaVar.H(1);
            int i = (iU & 31) * 3;
            int i2 = ijaVar.b;
            for (bpe bpeVar : bpeVarArr) {
                ijaVar.G(i2);
                bpeVar.b(ijaVar, i, 0);
                oyb.k(j != -9223372036854775807L);
                bpeVar.a(j, 1, i, 0, null);
            }
        }
    }

    public static final boolean s(int i, Set set) {
        String str;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            CharSequence charSequence = (CharSequence) it.next();
            switch (i) {
                case 1:
                    str = "MESSAGE_NORMAL_TEXT";
                    break;
                case 2:
                    str = "MESSAGE_BIG_EMOJI_TEXT";
                    break;
                case 3:
                    str = "MESSAGE_INPUT";
                    break;
                case 4:
                    str = "STICKERS_KEYBOARD";
                    break;
                case 5:
                    str = "CHATS_LIST";
                    break;
                case 6:
                    str = "REACTION_SELECT_PANEL";
                    break;
                case 7:
                    str = "REACTION_BADGE";
                    break;
                default:
                    throw null;
            }
            if (p0e.K(str, charSequence)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final RootController t(Activity activity) {
        efc efcVar = (efc) activity;
        if (efcVar.g().n()) {
            RootController rootController = (RootController) efcVar.g().g("RootController");
            efcVar.g().I();
            return rootController;
        }
        RootController rootController2 = new RootController();
        sgc sgcVarG = efcVar.g();
        vgc vgcVarF = n06.f(rootController2, null, null);
        vgcVarF.d("RootController");
        sgcVarG.R(vgcVarF);
        return rootController2;
    }

    public static fr6 u() {
        return ir6.g().f();
    }

    public static final void v(Activity activity, Intent intent) {
        String str;
        Object next;
        Object kccVar;
        ejb ejbVar;
        String action;
        int iHashCode;
        Object obj;
        String string;
        boolean zA = false;
        o2a o2aVar = o2a.a;
        h0a h0aVar = (h0a) o2aVar.getAccessor().c(h0a.class);
        if (h0aVar.a()) {
            h0aVar.b();
            return;
        }
        Long lH = null;
        if (intent.getAction() != null && (intent.getFlags() & 1048576) == 0 && (action = intent.getAction()) != null && ((iHashCode = action.hashCode()) == -1173264947 ? action.equals("android.intent.action.SEND") : iHashCode == -58484670 && action.equals("android.intent.action.SEND_MULTIPLE"))) {
            zu2 zu2Var = zu2.c;
            zu2Var.getClass();
            Bundle extras = intent.getExtras();
            if (extras != null && (obj = extras.get("android.intent.extra.shortcut.ID")) != null && (string = obj.toString()) != null) {
                lH = o0e.H(string);
            }
            d34 d34VarP1 = zu2Var.P1();
            Bundle bundle = new Bundle();
            bundle.putParcelable("ru.ok.tamtam.extra.DATA", intent);
            if (lH != null) {
                bundle.putLongArray("selected_ids", new long[]{lH.longValue()});
            }
            d34VarP1.b(":chats/share", bundle);
            return;
        }
        ((kx0) o2aVar.getAccessor().c(kx0.class)).getClass();
        udd.q("CallActionsProcessor", "handleCallRedirectActionIntent action=" + intent.getAction());
        sgc sgcVarC = o2aVar.o().f().C();
        String action2 = intent.getAction();
        if (action2 == null) {
            Uri data = intent.getData();
            if (data == null) {
                data = (Uri) fja.i(intent, "deep_link", Uri.class);
            }
            if (data != null) {
                List list = (List) wp1.a.getValue();
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (h0e.R(data.toString(), (String) it.next(), false)) {
                            zA = wp1.a(sgcVarC);
                            break;
                        }
                    }
                }
            }
        } else {
            f91 f91VarA = lu7.a(action2);
            if (!(f91VarA instanceof b91) && !(f91VarA instanceof w81)) {
                if (f91VarA instanceof c91) {
                    t97 t97Var = wp1.a;
                    String str2 = sgcVarC.g(":call-incoming") != null ? ":call-incoming" : null;
                    if (str2 == null) {
                        Iterator it2 = sgcVarC.e().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            String str3 = ((vgc) next).b;
                            if (str3 != null && h0e.R(str3, ":call-incoming", false)) {
                                break;
                            }
                        }
                        vgc vgcVar = (vgc) next;
                        str2 = vgcVar != null ? vgcVar.b : null;
                    }
                    if (str2 != null) {
                        sgcVarC.D(str2);
                    }
                    if (str2 == null) {
                        String stringExtra = intent.getStringExtra("incoming_param_name");
                        str = stringExtra != null ? stringExtra : "";
                        String stringExtra2 = intent.getStringExtra("incoming_param_avatar");
                        long longExtra = intent.getLongExtra("incoming_param_chat_id", 0L);
                        boolean booleanExtra = intent.getBooleanExtra("incoming_param_is_video", false);
                        d34 d34VarP12 = sr7.c.P1();
                        StringBuilder sbJ = m4b.j(":call-incoming?chat_id=", longExtra, "&call_name=", str);
                        sbJ.append("&call_avatar=");
                        sbJ.append(stringExtra2);
                        sbJ.append("&video_enabled=");
                        sbJ.append(booleanExtra);
                        d34VarP12.b(sbJ.toString(), null);
                    }
                } else if (f91VarA instanceof a91) {
                    if (!wp1.a(sgcVarC)) {
                        String stringExtra3 = intent.getStringExtra("link_param");
                        str = stringExtra3 != null ? stringExtra3 : "";
                        d34 d34VarP13 = sr7.c.P1();
                        mn mnVar = new mn(12);
                        mnVar.b = ":call-join-preview";
                        mnVar.T(str, "link");
                        d34VarP13.c(mnVar.u(), null);
                    }
                } else if (f91VarA instanceof d91) {
                    String stringExtra4 = intent.getStringExtra("call_id");
                    str = stringExtra4 != null ? stringExtra4 : "";
                    boolean booleanExtra2 = intent.getBooleanExtra("is_video", false);
                    String[] stringArrayExtra = intent.getStringArrayExtra("sdk_reasons");
                    if (stringArrayExtra == null) {
                        stringArrayExtra = new String[0];
                    }
                    sr7 sr7Var = sr7.c;
                    List listG0 = cs.g0(stringArrayExtra);
                    sr7Var.getClass();
                    StringBuilder sb = new StringBuilder();
                    sb.append(":call-rate?call_id=" + str + "&is_video=" + booleanExtra2);
                    if (!listG0.isEmpty()) {
                        sb.append("&sdk_reasons=".concat(o23.c0(listG0, ",", null, null, null, 62)));
                    }
                    sr7Var.P1().b(sb.toString(), null);
                }
            } else if (!wp1.a(sgcVarC)) {
                sr7.c.P1().b(":call-active", null);
            }
            zA = true;
        }
        if (zA) {
            udd.q(activity.getClass().getName(), "call detect");
            return;
        }
        Uri data2 = intent.getData();
        if (data2 == null) {
            data2 = (Uri) fja.i(intent, "deep_link", Uri.class);
        }
        if (data2 == null) {
            return;
        }
        o2a o2aVar2 = o2a.a;
        if (((d34) o2aVar2.getAccessor().c(d34.class)).c(data2, null)) {
            String stringExtra5 = intent.getStringExtra("external_callback_param_arg");
            if (stringExtra5 != null) {
                sr7.c.P1().b(":external_callback", jjd.j(new wia("params", stringExtra5)));
            }
            String name = activity.getClass().getName();
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, name, "deep link detect " + data2, null);
            }
            String stringExtra6 = intent.getStringExtra("push_action");
            if (stringExtra6 == null) {
                return;
            }
            if (!stringExtra6.equals("push_action_open_chat")) {
                if (stringExtra6.equals("push_action_open_chats")) {
                    nr9 nr9VarE = ((mr9) o2aVar2.getAccessor().c(mr9.class)).e();
                    nr9VarE.getClass();
                    String str4 = nr9.d;
                    udd.q(str4, "onNotificationOpened");
                    try {
                        nr9VarE.b().b("Action", Collections.singletonMap("p_op", "open_chats"));
                        return;
                    } catch (Exception e2) {
                        udd.s(str4, "onNotificationOpened: failed", e2);
                        ((r4a) nr9VarE.c()).c(new HandledException("failed to log notification open", e2), true);
                        return;
                    }
                }
                return;
            }
            try {
                kccVar = (ejb) fja.i(intent, "push_info", ejb.class);
            } catch (Throwable th) {
                kccVar = new kcc(th);
            }
            Throwable thA = mcc.a(kccVar);
            if (thA != null) {
                udd.S(activity.getClass().getName(), "fail to fetch push info", thA);
            }
            if (!(!(kccVar instanceof kcc)) || (ejbVar = (ejb) kccVar) == null) {
                return;
            }
            nr9 nr9VarE2 = ((mr9) o2a.a.getAccessor().c(mr9.class)).e();
            nr9VarE2.getClass();
            String str5 = nr9.d;
            udd.p(str5, "onNotificationOpenedForChat: %s", ejbVar);
            String str6 = ejbVar.b;
            if (str6 == null) {
                return;
            }
            try {
                nr9VarE2.b().b("Action", jjd.h(new wia("trid", Long.valueOf(ejbVar.a)), new wia("eKey", str6), new wia("p_op", "open_chat")));
            } catch (Exception e3) {
                udd.s(str5, "onNotificationOpenedForChat: failed", e3);
                ((r4a) nr9VarE2.c()).c(new HandledException("failed to log notification open for chat", e3), true);
            }
        }
    }

    public static y2b w(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        mi9 mi9Var = null;
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            si9 si9Var = (si9) it.next();
            linkedHashMap.put(Integer.valueOf(i), si9Var.a);
            for (li9 li9Var : si9Var.b) {
                Boolean bool = li9Var.c;
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                mi9 mi9Var2 = new mi9(li9Var.a, li9Var.b, i, zBooleanValue);
                arrayList.add(mi9Var2);
                if (zBooleanValue && mi9Var == null) {
                    mi9Var = mi9Var2;
                }
            }
            i = i2;
        }
        return new y2b(linkedHashMap, arrayList, mi9Var);
    }

    public abstract void A(Throwable th);

    public abstract void B(o39 o39Var);

    public void x() {
    }

    public void y() {
    }

    public void z() {
    }
}
