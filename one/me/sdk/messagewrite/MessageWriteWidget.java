package one.me.sdk.messagewrite;

import android.content.ClipData;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import defpackage.a24;
import defpackage.av8;
import defpackage.ax2;
import defpackage.baa;
import defpackage.baf;
import defpackage.bq8;
import defpackage.bv8;
import defpackage.ck3;
import defpackage.ck5;
import defpackage.cq8;
import defpackage.cv8;
import defpackage.d87;
import defpackage.dh4;
import defpackage.dq8;
import defpackage.dv8;
import defpackage.e07;
import defpackage.e3e;
import defpackage.e87;
import defpackage.eaf;
import defpackage.ek8;
import defpackage.eq8;
import defpackage.ev8;
import defpackage.ez3;
import defpackage.f03;
import defpackage.flb;
import defpackage.fv8;
import defpackage.gq3;
import defpackage.grd;
import defpackage.h0e;
import defpackage.h3c;
import defpackage.hge;
import defpackage.hhd;
import defpackage.hq8;
import defpackage.hrd;
import defpackage.i03;
import defpackage.ib7;
import defpackage.ik5;
import defpackage.inc;
import defpackage.ip;
import defpackage.iv8;
import defpackage.j01;
import defpackage.j03;
import defpackage.jb5;
import defpackage.jjd;
import defpackage.jme;
import defpackage.jq8;
import defpackage.jrf;
import defpackage.jue;
import defpackage.k77;
import defpackage.khb;
import defpackage.lv8;
import defpackage.m7c;
import defpackage.me4;
import defpackage.mge;
import defpackage.mv8;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nl0;
import defpackage.nq3;
import defpackage.nsf;
import defpackage.nt8;
import defpackage.nu8;
import defpackage.nv8;
import defpackage.o23;
import defpackage.ob7;
import defpackage.ov8;
import defpackage.pt8;
import defpackage.pu8;
import defpackage.pv8;
import defpackage.qhc;
import defpackage.qna;
import defpackage.qu8;
import defpackage.r2e;
import defpackage.rt8;
import defpackage.rx9;
import defpackage.s16;
import defpackage.su8;
import defpackage.t97;
import defpackage.taf;
import defpackage.tq3;
import defpackage.tt8;
import defpackage.tu7;
import defpackage.uu8;
import defpackage.v11;
import defpackage.vp8;
import defpackage.vt8;
import defpackage.vu7;
import defpackage.vu8;
import defpackage.wia;
import defpackage.wk7;
import defpackage.wn6;
import defpackage.wpb;
import defpackage.wu8;
import defpackage.wx3;
import defpackage.x2e;
import defpackage.x54;
import defpackage.xu8;
import defpackage.xuf;
import defpackage.xv5;
import defpackage.y9a;
import defpackage.yu8;
import defpackage.zu8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import one.me.sdk.arch.Widget;
import one.me.sdk.messagewrite.MessageWriteWidget;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\f¨\u0006\r"}, d2 = {"Lone/me/sdk/messagewrite/MessageWriteWidget;", "Lone/me/sdk/arch/Widget;", "Ld87;", "Ltq3;", "Lvp8;", "Lj03;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "(Ljava/lang/String;Lx54;)V", "message-write-widget_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class MessageWriteWidget extends Widget implements d87, tq3, vp8, j03 {
    public static final /* synthetic */ k77[] J0;
    public final n0c A0;
    public final nl0 B0;
    public final n0c C0;
    public final n0c D0;
    public tu7 E0;
    public nq3 F0;
    public final grd G0;
    public jme H0;
    public int I0;
    public final wk7 X;
    public final t97 Y;
    public final t97 Z;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 o;
    public final t97 w0;
    public final t97 x0;
    public final n0c y0;
    public final n0c z0;

    static {
        khb khbVar = new khb(MessageWriteWidget.class, "rootView", "getRootView()Landroid/widget/LinearLayout;", 0);
        n7c n7cVar = m7c.a;
        J0 = new k77[]{khbVar, wn6.e(n7cVar, MessageWriteWidget.class, "container", "getContainer()Landroid/widget/FrameLayout;", 0), wn6.f(MessageWriteWidget.class, "inputView", "getInputView()Lone/me/sdk/uikit/common/chat/MessageInputView;", 0, n7cVar), wn6.f(MessageWriteWidget.class, "quoteView", "getQuoteView()Lone/me/sdk/uikit/common/chat/QuoteView;", 0, n7cVar), wn6.f(MessageWriteWidget.class, "recordControlsContainer", "getRecordControlsContainer()Landroid/view/ViewGroup;", 0, n7cVar), wn6.f(MessageWriteWidget.class, "recordControlsRouter", "getRecordControlsRouter()Lone/me/sdk/arch/navigation/ChildSlotRouter;", 0, n7cVar)};
    }

    public MessageWriteWidget(String str, x54 x54Var) {
        this(jjd.j(new wia("arg_scope_id", new inc(str))));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void A0(defpackage.flb r4, boolean r5) {
        /*
            android.widget.TextView r0 = r4.getTitleView()
            float r0 = defpackage.tge.e(r0)
            int r0 = defpackage.xy6.C(r0)
            r1 = 0
            if (r5 == 0) goto L20
            android.widget.TextView r2 = r4.getTitleView()
            b1f r2 = defpackage.tge.a(r2)
            if (r2 == 0) goto L1c
            int r2 = r2.a
            goto L1d
        L1c:
            r2 = r1
        L1d:
            if (r2 != r0) goto L20
            return
        L20:
            if (r5 == 0) goto L41
            android.widget.TextView r5 = r4.getTitleView()
            b1f r5 = defpackage.tge.a(r5)
            if (r5 == 0) goto L2e
            int r1 = r5.a
        L2e:
            if (r1 == r0) goto L41
            b1f r5 = new b1f
            android.content.Context r1 = r4.getContext()
            xz6 r2 = new xz6
            r3 = 20
            r2.<init>(r3)
            r5.<init>(r1, r0, r2)
            goto L42
        L41:
            r5 = 0
        L42:
            android.widget.TextView r4 = r4.getTitleView()
            defpackage.tge.d(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.sdk.messagewrite.MessageWriteWidget.A0(flb, boolean):void");
    }

    public static final void l0(MessageWriteWidget messageWriteWidget, nt8 nt8Var) {
        tt8 tt8Var;
        messageWriteWidget.getClass();
        String str = null;
        CharSequence charSequence = nt8Var != null ? nt8Var.b : null;
        if (nt8Var == null) {
            charSequence = null;
        }
        if (nt8Var == null) {
            messageWriteWidget.p0().setRightOuterIconActionState(new bq8());
            messageWriteWidget.p0().setText(null);
            messageWriteWidget.p0().setRightInnerIconVisible(true);
        } else {
            messageWriteWidget.p0().setRightOuterIconActionState(nt8Var.d ? dq8.a : eq8.a);
            if (nt8Var.e) {
                messageWriteWidget.p0().setText(null);
                messageWriteWidget.p0().f(charSequence);
            }
            messageWriteWidget.p0().setRightInnerIconVisible(false);
        }
        messageWriteWidget.v0().r(charSequence);
        messageWriteWidget.y0(nt8Var != null ? nt8Var.c : null);
        nl0 nl0Var = messageWriteWidget.B0;
        if (!ek8.L(nl0Var)) {
            if (nl0Var.a()) {
                messageWriteWidget.r0().setImageClickListener(null);
                return;
            }
            return;
        }
        messageWriteWidget.r0().setCounter((Integer) null);
        if (nt8Var != null && (tt8Var = nt8Var.c) != null) {
            str = tt8Var.e;
        }
        if (!(str == null || str.length() == 0)) {
            messageWriteWidget.r0().setDrawOverlay(true);
        }
        messageWriteWidget.r0().setImageClickListener(new pu8(messageWriteWidget, 1));
    }

    public static final void m0(MessageWriteWidget messageWriteWidget, pt8 pt8Var) {
        rt8 rt8Var;
        Integer num;
        rt8 rt8Var2;
        messageWriteWidget.getClass();
        tt8 tt8Var = pt8Var != null ? pt8Var.e : null;
        CharSequence charSequence = (pt8Var == null || (rt8Var2 = pt8Var.d) == null) ? null : rt8Var2.a;
        int iIntValue = (pt8Var == null || (rt8Var = pt8Var.d) == null || (num = rt8Var.b) == null) ? 0 : num.intValue();
        if ((pt8Var != null ? pt8Var.d : null) != null && !hhd.f(messageWriteWidget.p0().getText(), charSequence)) {
            messageWriteWidget.p0().setText(charSequence);
            messageWriteWidget.p0().h(iIntValue);
        }
        messageWriteWidget.p0().setRightInnerIconVisible(tt8Var == null);
        messageWriteWidget.p0().setRightOuterIconActionState(tt8Var == null ? new bq8() : cq8.a);
        messageWriteWidget.y0(tt8Var);
    }

    public static final void n0(MessageWriteWidget messageWriteWidget, tt8 tt8Var) {
        if (tt8Var == null) {
            messageWriteWidget.y0(tt8Var);
            return;
        }
        messageWriteWidget.p0().setRightOuterIconActionState(new bq8());
        messageWriteWidget.p0().setRightInnerIconVisible(true);
        if (ek8.L(messageWriteWidget.B0) && messageWriteWidget.u0().P0.a.getValue() != null) {
            messageWriteWidget.p0().setText(null);
        }
        messageWriteWidget.y0(tt8Var);
    }

    public final void B0(hge hgeVar, boolean z) {
        flb flbVarR0 = r0();
        flbVarR0.getLocationOnScreen(new int[2]);
        WindowInsets rootWindowInsets = requireView().getRootWindowInsets();
        int i = rootWindowInsets != null ? nsf.f(null, rootWindowInsets).a.f(7).d : 0;
        int i2 = e87.a;
        Point point = new Point(a24.X(6 * dh4.c().getDisplayMetrics().density), me4.p(4, dh4.c().getDisplayMetrics().density, r0().getHeight() + p0().getHeight() + i + (e87.b(e87.c) ? e87.a(getContext()) : 0)));
        jme jmeVar = this.H0;
        if (jmeVar != null) {
            jmeVar.dismiss();
        }
        jme jmeVar2 = new jme(getContext(), flbVarR0, new ib7(28), (s16) null, 0, 1, 56);
        jmeVar2.d(hgeVar);
        jmeVar2.e(point, 8388691, z ? 2500L : 800L);
        jmeVar2.setOnDismissListener(new su8(this, 1));
        this.H0 = jmeVar2;
    }

    public final void C0(flb flbVar, tt8 tt8Var) {
        Drawable drawableB;
        A0(flbVar, tt8Var.c);
        Integer num = tt8Var.i;
        if (num != null) {
            drawableB = gq3.b(flbVar.getContext(), num.intValue());
            if (drawableB == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        } else {
            drawableB = null;
        }
        flbVar.setStartIconDrawable(drawableB);
        if (num != null && tt8Var.a == 3) {
            nu8 nu8VarU0 = u0();
            if (!((i03) ((f03) nu8VarU0.c.getValue())).g.getBoolean("app.onboarding.author_visibility", false)) {
                nu8VarU0.Q0.m(null, jue.a);
                ((i03) ((f03) nu8VarU0.c.getValue())).i("app.onboarding.author_visibility", true);
            }
            flbVar.setStartIconClickListener(new xv5(this, 16, tt8Var));
        }
        CharSequence charSequenceA = tt8Var.b.a(flbVar.getContext());
        if (charSequenceA == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        flbVar.setTitle(charSequenceA);
        mge mgeVar = tt8Var.d;
        flbVar.setBody(mgeVar != null ? mgeVar.a(flbVar.getContext()) : null);
        flbVar.a(tt8Var.e, tt8Var.f);
        flbVar.setCounter(tt8Var.g);
        flbVar.setDrawOverlay(false);
    }

    @Override // defpackage.d87
    public final void N() {
        hq8 hq8Var = p0().c;
        hq8Var.setShowSoftInputOnFocus(true);
        hq8Var.setOnFocusChangeListener(null);
    }

    @Override // defpackage.d87
    public final void m() {
        p0().e(false);
    }

    public final void o0(boolean z) {
        if (isAttached()) {
            k77[] k77VarArr = J0;
            k77 k77Var = k77VarArr[4];
            n0c n0cVar = this.C0;
            ((ViewGroup) n0cVar.T0(this, k77Var)).setClipChildren(z);
            ((ViewGroup) n0cVar.T0(this, k77VarArr[4])).setClipToPadding(z);
            k77 k77Var2 = k77VarArr[1];
            n0c n0cVar2 = this.z0;
            ((FrameLayout) n0cVar2.T0(this, k77Var2)).setClipChildren(z);
            ((FrameLayout) n0cVar2.T0(this, k77VarArr[1])).setClipToPadding(z);
            t0().setClipChildren(z);
            t0().setClipToPadding(z);
            ViewParent parent = t0().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.setClipChildren(z);
            }
            ViewParent parent2 = t0().getParent();
            ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup2 != null) {
                viewGroup2.setClipToPadding(z);
            }
            ViewParent parent3 = t0().getParent().getParent();
            ViewGroup viewGroup3 = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
            if (viewGroup3 != null) {
                viewGroup3.setClipChildren(z);
            }
            ViewParent parent4 = t0().getParent().getParent();
            ViewGroup viewGroup4 = parent4 instanceof ViewGroup ? (ViewGroup) parent4 : null;
            if (viewGroup4 != null) {
                viewGroup4.setClipToPadding(z);
            }
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        qu8 qu8Var = new qu8(this, 2);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setId(y9a.y);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        qu8Var.invoke(linearLayout);
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        jme jmeVar = this.H0;
        if (jmeVar != null) {
            jmeVar.dismiss();
        }
        this.H0 = null;
        m();
        this.E0 = null;
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        int i2 = 0;
        if (i == 160) {
            int length = iArr.length;
            while (i2 < length) {
                if (iArr[i2] == -1) {
                    qna.l(q0(), new jrf(this, 1), strArr, iArr, qna.h, baa.b, baa.c);
                    return;
                }
                i2++;
            }
            return;
        }
        if (i != 181) {
            return;
        }
        int length2 = iArr.length;
        while (i2 < length2) {
            if (iArr[i2] == -1) {
                qna.l(q0(), new jrf(this, 1), strArr, iArr, qna.p, w0(), baa.h);
                return;
            }
            i2++;
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        boolean z;
        int i = 0;
        int i2 = 4;
        int i3 = 1;
        int i4 = 2;
        int i5 = 5;
        ik5 ik5Var = u0().W0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(ik5Var, getViewLifecycleOwner().R(), ob7Var), new xu8(null, this, view), i5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new v11(e87.f, this.G0, new j01(3, null, i4), i2), getViewLifecycleOwner().R(), ob7Var), new pv8(null, this), i5), getViewLifecycleScope());
        jq8 jq8VarP0 = p0();
        final qu8 qu8Var = new qu8(this, i2);
        jq8VarP0.getClass();
        String[] strArr = {"image/jpeg", "image/gif"};
        rx9 rx9Var = new rx9() { // from class: yp8
            @Override // defpackage.rx9
            public final xp3 a(View view2, xp3 xp3Var) {
                up3 nfcVar;
                up3 nfcVar2;
                Pair pairCreate;
                wp3 wp3Var = xp3Var.a;
                ClipData clipDataA = wp3Var.a();
                Uri uri = null;
                if (clipDataA.getItemCount() == 1) {
                    boolean z2 = clipDataA.getItemAt(0).getUri() != null;
                    xp3 xp3Var2 = z2 ? xp3Var : null;
                    if (z2) {
                        xp3Var = null;
                    }
                    pairCreate = Pair.create(xp3Var2, xp3Var);
                } else {
                    ArrayList arrayList = null;
                    ArrayList arrayList2 = null;
                    for (int i6 = 0; i6 < clipDataA.getItemCount(); i6++) {
                        ClipData.Item itemAt = clipDataA.getItemAt(i6);
                        if (itemAt.getUri() != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(itemAt);
                        } else {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(itemAt);
                        }
                    }
                    Pair pairCreate2 = arrayList == null ? Pair.create(null, clipDataA) : arrayList2 == null ? Pair.create(clipDataA, null) : Pair.create(xp3.a(clipDataA.getDescription(), arrayList), xp3.a(clipDataA.getDescription(), arrayList2));
                    if (pairCreate2.first == null) {
                        pairCreate = Pair.create(null, xp3Var);
                    } else if (pairCreate2.second == null) {
                        pairCreate = Pair.create(xp3Var, null);
                    } else {
                        int i7 = Build.VERSION.SDK_INT;
                        if (i7 >= 31) {
                            nfcVar = new nfc(xp3Var);
                        } else {
                            vp3 vp3Var = new vp3();
                            vp3Var.b = wp3Var.a();
                            vp3Var.c = wp3Var.l();
                            vp3Var.o = wp3Var.getFlags();
                            vp3Var.X = wp3Var.d();
                            vp3Var.Y = wp3Var.getExtras();
                            nfcVar = vp3Var;
                        }
                        nfcVar.h((ClipData) pairCreate2.first);
                        xp3 xp3VarBuild = nfcVar.build();
                        if (i7 >= 31) {
                            nfcVar2 = new nfc(xp3Var);
                        } else {
                            vp3 vp3Var2 = new vp3();
                            vp3Var2.b = wp3Var.a();
                            vp3Var2.c = wp3Var.l();
                            vp3Var2.o = wp3Var.getFlags();
                            vp3Var2.X = wp3Var.d();
                            vp3Var2.Y = wp3Var.getExtras();
                            nfcVar2 = vp3Var2;
                        }
                        nfcVar2.h((ClipData) pairCreate2.second);
                        pairCreate = Pair.create(xp3VarBuild, nfcVar2.build());
                    }
                }
                xp3 xp3Var3 = (xp3) pairCreate.first;
                xp3 xp3Var4 = (xp3) pairCreate.second;
                if (xp3Var3 != null) {
                    wp3 wp3Var2 = xp3Var3.a;
                    if (wp3Var2.a().getItemCount() > 0) {
                        uri = wp3Var2.a().getItemAt(0).getUri();
                    }
                }
                if (uri != null) {
                    qu8Var.invoke(uri);
                }
                return xp3Var4;
            }
        };
        WeakHashMap weakHashMap = eaf.a;
        int i6 = Build.VERSION.SDK_INT;
        hq8 hq8Var = jq8VarP0.c;
        if (i6 >= 31) {
            baf.c(hq8Var, strArr, rx9Var);
        } else {
            int i7 = 0;
            while (true) {
                if (i7 >= 2) {
                    z = false;
                    break;
                } else {
                    if (strArr[i7].startsWith("*")) {
                        z = true;
                        break;
                    }
                    i7++;
                }
            }
            e07.j("A MIME type set here must not start with *: " + Arrays.toString(strArr), !z);
            hq8Var.setTag(wpb.tag_on_receive_content_mime_types, strArr);
            hq8Var.setTag(wpb.tag_on_receive_content_listener, rx9Var);
        }
        e3e e3eVarV0 = v0();
        e3eVarV0.V0 = new ck3(e3eVarV0, i4, this);
        ez3.N(new ck5(wx3.e(p0().getMessageState(), getViewLifecycleOwner().R(), ob7Var), new yu8(null, this), i5), getViewLifecycleScope());
        ez3.N(new ck5(p0().getMessagePosition(), new mv8(null, this), i5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new ik5(v0().J0, i4), getViewLifecycleOwner().R(), ob7Var), new zu8(null, this), i5), getViewLifecycleScope());
        ez3.N(new ck5(v0().P0, new nv8(null, this), i5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new ik5(v0().N0, i4), getViewLifecycleOwner().R(), ob7Var), new av8(null, this), i5), getViewLifecycleScope());
        ez3.N(new ck5(new ik5(((vu7) this.c.getValue()).b, i4), new ov8(null, this), i5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(u0().J0, getViewLifecycleOwner().R(), ob7Var), new bv8(null, this), i5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(u0().F0, getViewLifecycleOwner().R(), ob7Var), new cv8(null, this), i5), getViewLifecycleScope());
        e07.B(new ck5(u0().Y0, new lv8(null, this), i5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new iv8(u0().N0, this, i), getViewLifecycleOwner().R(), ob7Var), new dv8(null, this), i5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new iv8(u0().P0, this, i3), getViewLifecycleOwner().R(), ob7Var), new ev8(null, this), i5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new iv8(u0().V0, this, i4), getViewLifecycleOwner().R(), ob7Var), new fv8(null, this), i5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new ik5(u0().R0, i4), getViewLifecycleOwner().R(), ob7Var), new uu8(null, this), i5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(u0().X0, getViewLifecycleOwner().R(), ob7Var), new vu8(null, this), i5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((h3c) this.o.getValue()).X, getViewLifecycleOwner().R(), ob7Var), new wu8(null, this), i5), getViewLifecycleScope());
    }

    public final jq8 p0() {
        return (jq8) this.A0.T0(this, J0[2]);
    }

    public final qna q0() {
        return (qna) this.w0.getValue();
    }

    public final flb r0() {
        k77 k77Var = J0[3];
        return (flb) this.B0.getValue();
    }

    public final ax2 s0() {
        return (ax2) this.D0.T0(this, J0[5]);
    }

    public final LinearLayout t0() {
        return (LinearLayout) this.y0.T0(this, J0[0]);
    }

    public final nu8 u0() {
        return (nu8) this.a.getValue();
    }

    public final e3e v0() {
        return (e3e) this.b.getValue();
    }

    public final int w0() {
        boolean zB = q0().b(qna.l);
        boolean zB2 = q0().b(qna.h);
        return (zB || !zB2) ? (zB2 || !zB) ? baa.j : baa.d : baa.i;
    }

    public final void x0() {
        nu8 nu8VarU0 = u0();
        CharSequence text = p0().getText();
        nu8VarU0.getClass();
        taf.o(nu8VarU0.D0, new vt8(text));
        p0().setText(null);
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        x2e x2eVar;
        grd grdVar;
        Object value;
        r2e r2eVar = (r2e) o23.X(v0().P0.l());
        if (r2eVar == null || (x2eVar = r2eVar.b) == null) {
            return;
        }
        String str = (String) o23.Y(i, x2eVar.Y);
        if (str != null) {
            e3e e3eVarV0 = v0();
            x2e x2eVar2 = new x2e(x2eVar.a, x2eVar.b, x2eVar.c, str, x2eVar.X, x2eVar.Y, x2eVar.Z);
            do {
                grdVar = e3eVarV0.M0;
                value = grdVar.getValue();
            } while (!grdVar.b(value, x2eVar2));
        }
        v0().O0.setValue(null);
    }

    public final void y0(tt8 tt8Var) {
        int i = this.I0;
        this.I0 = tt8Var != null ? tt8Var.a : 0;
        nl0 nl0Var = this.B0;
        if (tt8Var == null && ek8.L(nl0Var)) {
            r0().setVisibility(8);
            return;
        }
        if (tt8Var == null || ek8.L(nl0Var)) {
            if (tt8Var != null) {
                C0(r0(), tt8Var);
                p0().requestFocus();
                if (i != this.I0) {
                    p0().e(true);
                    return;
                }
                return;
            }
            return;
        }
        View viewRequireView = requireView();
        LinearLayout linearLayout = viewRequireView instanceof LinearLayout ? (LinearLayout) viewRequireView : null;
        if (linearLayout != null) {
            ek8.d(linearLayout, r0(), 0);
        }
        C0(r0(), tt8Var);
        r0().setVisibility(0);
        p0().requestFocus();
        p0().e(true);
    }

    public final void z0() {
        CharSequence text = p0().getText();
        if ((text == null || h0e.c0(text)) && !u0().t()) {
            return;
        }
        nu8 nu8VarU0 = u0();
        k77[] k77VarArr = nu8.Z0;
        nu8VarU0.B(text, false);
        p0().setText(null);
    }

    public MessageWriteWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        Object objE = ek8.E(bundle, "arg_scope_id", inc.class);
        if (objE != null) {
            this.a = m40getSharedViewModelcp94BC8(((inc) ((Parcelable) objE)).a, nu8.class, null);
            Object objE2 = ek8.E(bundle, "arg_scope_id", inc.class);
            if (objE2 != null) {
                this.b = m40getSharedViewModelcp94BC8(((inc) ((Parcelable) objE2)).a, e3e.class, null);
                Object objE3 = ek8.E(bundle, "arg_scope_id", inc.class);
                if (objE3 != null) {
                    this.c = m40getSharedViewModelcp94BC8(((inc) ((Parcelable) objE3)).a, vu7.class, null);
                    Object objE4 = ek8.E(bundle, "arg_scope_id", inc.class);
                    if (objE4 != null) {
                        this.o = m40getSharedViewModelcp94BC8(((inc) ((Parcelable) objE4)).a, h3c.class, null);
                        xuf xufVar = xuf.a;
                        this.X = (wk7) xufVar.getAccessor().c(wk7.class);
                        this.Y = xufVar.getAccessor().d(ip.class);
                        this.Z = xufVar.getAccessor().d(jb5.class);
                        this.w0 = xufVar.getAccessor().d(qna.class);
                        final int i = 0;
                        this.x0 = ez3.O(3, new s16(this) { // from class: ou8
                            public final /* synthetic */ MessageWriteWidget b;

                            {
                                this.b = this;
                            }

                            @Override // defpackage.s16
                            public final Object invoke() {
                                int i2 = 3;
                                int i3 = 0;
                                MessageWriteWidget messageWriteWidget = this.b;
                                switch (i) {
                                    case 0:
                                        return Boolean.valueOf(((kp) ((ip) messageWriteWidget.Y.getValue())).g.getBoolean("app.messages.send.by.enter", false));
                                    default:
                                        k77[] k77VarArr = MessageWriteWidget.J0;
                                        flb flbVar = new flb(messageWriteWidget.getContext());
                                        flbVar.setLayoutParams(new ViewGroup.LayoutParams(-1, a24.X(52 * dh4.c().getDisplayMetrics().density)));
                                        flbVar.setEndIconDrawable(gq3.b(flbVar.getContext(), phc.w));
                                        flbVar.setEndIconClickListener(new pu8(messageWriteWidget, i3));
                                        urd.B(new pf0(i2, (Continuation) null, 9), flbVar);
                                        if (!flbVar.isLaidOut() || flbVar.isLayoutRequested()) {
                                            flbVar.addOnLayoutChangeListener(new zm1(flbVar, i2, messageWriteWidget));
                                        } else if (tge.c(flbVar.getTitleView())) {
                                            MessageWriteWidget.A0(flbVar, true);
                                        }
                                        return flbVar;
                                }
                            }
                        });
                        this.y0 = viewBinding(y9a.y);
                        this.z0 = viewBinding(y9a.w);
                        this.A0 = viewBinding(qhc.W);
                        final int i2 = 1;
                        this.B0 = binding(new s16(this) { // from class: ou8
                            public final /* synthetic */ MessageWriteWidget b;

                            {
                                this.b = this;
                            }

                            @Override // defpackage.s16
                            public final Object invoke() {
                                int i22 = 3;
                                int i3 = 0;
                                MessageWriteWidget messageWriteWidget = this.b;
                                switch (i2) {
                                    case 0:
                                        return Boolean.valueOf(((kp) ((ip) messageWriteWidget.Y.getValue())).g.getBoolean("app.messages.send.by.enter", false));
                                    default:
                                        k77[] k77VarArr = MessageWriteWidget.J0;
                                        flb flbVar = new flb(messageWriteWidget.getContext());
                                        flbVar.setLayoutParams(new ViewGroup.LayoutParams(-1, a24.X(52 * dh4.c().getDisplayMetrics().density)));
                                        flbVar.setEndIconDrawable(gq3.b(flbVar.getContext(), phc.w));
                                        flbVar.setEndIconClickListener(new pu8(messageWriteWidget, i3));
                                        urd.B(new pf0(i22, (Continuation) null, 9), flbVar);
                                        if (!flbVar.isLaidOut() || flbVar.isLayoutRequested()) {
                                            flbVar.addOnLayoutChangeListener(new zm1(flbVar, i22, messageWriteWidget));
                                        } else if (tge.c(flbVar.getTitleView())) {
                                            MessageWriteWidget.A0(flbVar, true);
                                        }
                                        return flbVar;
                                }
                            }
                        });
                        int i3 = y9a.x;
                        this.C0 = viewBinding(i3);
                        this.D0 = childSlotRouter(i3);
                        this.G0 = hrd.a(Boolean.FALSE);
                        return;
                    }
                    throw new IllegalArgumentException(wn6.i("No value passed for key arg_scope_id of type ", inc.class.getSimpleName(), " in bundle").toString());
                }
                throw new IllegalArgumentException(wn6.i("No value passed for key arg_scope_id of type ", inc.class.getSimpleName(), " in bundle").toString());
            }
            throw new IllegalArgumentException(wn6.i("No value passed for key arg_scope_id of type ", inc.class.getSimpleName(), " in bundle").toString());
        }
        throw new IllegalArgumentException(wn6.i("No value passed for key arg_scope_id of type ", inc.class.getSimpleName(), " in bundle").toString());
    }
}
