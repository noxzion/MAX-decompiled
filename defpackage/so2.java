package defpackage;

import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import one.me.sdk.uikit.common.button.OneMeButton;
import one.me.startconversation.chattitleicon.ChatTitleIconScreen;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final /* synthetic */ class so2 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ChatTitleIconScreen b;

    public /* synthetic */ so2(ChatTitleIconScreen chatTitleIconScreen, int i) {
        this.a = i;
        this.b = chatTitleIconScreen;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 3;
        Continuation continuation = null;
        final int i6 = 1;
        final ChatTitleIconScreen chatTitleIconScreen = this.b;
        boolean z = false;
        z = false;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ChatTitleIconScreen.D0;
                chatTitleIconScreen.q0().C0.m(null, new zo2(null, null, null));
                return jue.a;
            case 1:
                k77[] k77VarArr2 = ChatTitleIconScreen.D0;
                int iOrdinal = chatTitleIconScreen.p0().ordinal();
                if (iOrdinal == 0) {
                    return mnc.CREATE_CHAT_INFO;
                }
                if (iOrdinal == 1) {
                    return mnc.CREATE_CHANNEL_INFO;
                }
                throw new NoWhenBranchMatchedException();
            case 2:
                k77[] k77VarArr3 = ChatTitleIconScreen.D0;
                nea neaVar = new nea(chatTitleIconScreen.getContext(), 6);
                neaVar.setId(kca.j);
                neaVar.setLayoutParams(new re3(-1, -2));
                neaVar.setForm(fea.a);
                int iOrdinal2 = chatTitleIconScreen.p0().ordinal();
                if (iOrdinal2 == 0) {
                    i = lca.s;
                } else {
                    if (iOrdinal2 != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = lca.t;
                }
                neaVar.setTitle(i);
                neaVar.setLeftActions(new vda(new l(24, neaVar)));
                return neaVar;
            case 3:
                k77[] k77VarArr4 = ChatTitleIconScreen.D0;
                TextView textView = new TextView(chatTitleIconScreen.getContext());
                textView.setId(kca.f);
                textView.setLayoutParams(new re3(0, -2));
                textView.setGravity(17);
                float f = 12;
                textView.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f), 0, a24.X(f * dh4.c().getDisplayMetrics().density), 0);
                int iOrdinal3 = chatTitleIconScreen.p0().ordinal();
                if (iOrdinal3 == 0) {
                    i2 = lca.n;
                } else {
                    if (iOrdinal3 != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i2 = lca.o;
                }
                textView.setText(i2);
                urd.B(new y9(3, null, 6), textView);
                return textView;
            case 4:
                k77[] k77VarArr5 = ChatTitleIconScreen.D0;
                mz9 mz9Var = new mz9(chatTitleIconScreen.getContext());
                mz9Var.setId(kca.h);
                float f2 = 96;
                mz9Var.setLayoutParams(new re3(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                mz9.h(mz9Var, gq3.b(chatTitleIconScreen.getContext(), phc.h0), null, 30);
                mz9Var.setAvatarShape(dz9.a);
                final int i7 = z ? 1 : 0;
                a24.Z(mz9Var, 300L, new View.OnClickListener() { // from class: ro2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        String strY;
                        str = null;
                        final String str = null;
                        ChatTitleIconScreen chatTitleIconScreen2 = chatTitleIconScreen;
                        switch (i7) {
                            case 0:
                                k77[] k77VarArr6 = ChatTitleIconScreen.D0;
                                bm3.p(chatTitleIconScreen2);
                                chatTitleIconScreen2.q0().getClass();
                                List listB = p23.B(new kc3(kca.b, new hge(lca.j), 3, false), new kc3(kca.c, new hge(lca.k), 3, false), new kc3(kca.a, new hge(lca.i), 2, false));
                                k77[] k77VarArr7 = BottomSheetWidget.B0;
                                jc3 jc3VarC = rf0.c(lca.h, 6, null);
                                Iterator it = listB.iterator();
                                while (it.hasNext()) {
                                    jc3VarC.a((kc3) it.next());
                                }
                                ConfirmationBottomSheet confirmationBottomSheetE = jc3VarC.e();
                                confirmationBottomSheetE.setTargetController(chatTitleIconScreen2);
                                rr3 parentController = chatTitleIconScreen2;
                                while (parentController.getParentController() != null) {
                                    parentController = parentController.getParentController();
                                }
                                ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                                sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
                                confirmationBottomSheetE.y0(chatTitleIconScreen2);
                                if (sgcVarS != null) {
                                    vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                                    rf0.k(false, vgcVar, true, "BottomSheetWidget");
                                    sgcVarS.G(vgcVar);
                                    return;
                                }
                                return;
                            default:
                                k77[] k77VarArr8 = ChatTitleIconScreen.D0;
                                bm3.p(chatTitleIconScreen2);
                                chatTitleIconScreen2.o0().setProgressEnabled(true);
                                gp2 gp2VarQ0 = chatTitleIconScreen2.q0();
                                int iOrdinal4 = gp2VarQ0.c.ordinal();
                                if (iOrdinal4 != 0) {
                                    if (iOrdinal4 != 1) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    gp2VarQ0.H0.o1(gp2VarQ0, gp2.M0[0], taf.n(gp2VarQ0, ((n3a) ((pae) gp2VarQ0.Z.getValue())).b(), null, new ep2(gp2VarQ0, null), 2));
                                    return;
                                }
                                final t52 t52Var = (t52) gp2VarQ0.x0.getValue();
                                final List listF0 = cs.f0(gp2VarQ0.b);
                                final String str2 = gp2VarQ0.K0;
                                String str3 = ((zo2) gp2VarQ0.C0.getValue()).b;
                                if (str3 != null && (strY = at7.y(str3)) != null) {
                                    str = strY;
                                }
                                zx1 zx1Var = new zx1(13, gp2VarQ0);
                                t52Var.getClass();
                                Callable callable = new Callable() { // from class: r52
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        t52 t52Var2 = t52Var;
                                        t52Var2.getClass();
                                        StringBuilder sb = new StringBuilder("createMultiChat, contacts.size() = ");
                                        List list = listF0;
                                        sb.append(list.size());
                                        udd.q("t52", sb.toString());
                                        n62 n62Var = n62.b;
                                        String str4 = str;
                                        String str5 = str2;
                                        i22 i22VarB = t52Var2.b(n62Var, list, str5, str4);
                                        r00 r00Var = new r00();
                                        r00Var.a = s00.b;
                                        r00Var.l = 3;
                                        r00Var.c = list;
                                        r00Var.d = str5;
                                        ((luf) t52Var2.w.get()).a(new h0d(new g0d(i22VarB.a, r00Var.a(), 1), (byte) 0));
                                        return i22VarB;
                                    }
                                };
                                qmc qmcVarB = cnc.b();
                                wwc wwcVar = tic.a;
                                new mv9(1, new sic(0, callable)).m(qmcVarB).i(t52Var.u).k(new pn1(zx1Var, 2, new lpa(15)));
                                return;
                        }
                    }
                });
                mz9Var.setCloseBadgeClickListener(new so2(chatTitleIconScreen, z ? 1 : 0));
                return mz9Var;
            case 5:
                k77[] k77VarArr6 = ChatTitleIconScreen.D0;
                mda mdaVar = new mda(chatTitleIconScreen.getContext());
                mdaVar.setId(kca.i);
                mdaVar.setLayoutParams(new re3(0, -2));
                float f3 = 12;
                mdaVar.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f3), 0, a24.X(f3 * dh4.c().getDisplayMetrics().density), 0);
                int iOrdinal4 = chatTitleIconScreen.p0().ordinal();
                if (iOrdinal4 == 0) {
                    i3 = lca.q;
                } else {
                    if (iOrdinal4 != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i3 = lca.r;
                }
                mdaVar.setHint(d8.u(mdaVar.getContext(), i3));
                mdaVar.setText(chatTitleIconScreen.q0().K0);
                mdaVar.setBackgroundColorAttr(Integer.valueOf(j9a.a));
                vqc vqcVar = (vqc) ((xzc) chatTitleIconScreen.b.getValue());
                vqcVar.getClass();
                mdaVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter((int) vqcVar.o(PmsKey.f70maxthemelength, 200))});
                urd.B(new to2(3, null, 0), mdaVar);
                final int i8 = z ? 1 : 0;
                mdaVar.b(new u16() { // from class: qo2
                    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
                    @Override // defpackage.u16
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object invoke(java.lang.Object r9) {
                        /*
                            r8 = this;
                            jue r0 = defpackage.jue.a
                            one.me.startconversation.chattitleicon.ChatTitleIconScreen r1 = r1
                            int r8 = r2
                            switch(r8) {
                                case 0: goto L1c;
                                default: goto L9;
                            }
                        L9:
                            java.lang.String r9 = (java.lang.String) r9
                            k77[] r8 = one.me.startconversation.chattitleicon.ChatTitleIconScreen.D0
                            gp2 r8 = r1.q0()
                            java.lang.CharSequence r9 = defpackage.h0e.B0(r9)
                            java.lang.String r9 = r9.toString()
                            r8.L0 = r9
                            return r0
                        L1c:
                            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                            k77[] r8 = one.me.startconversation.chattitleicon.ChatTitleIconScreen.D0
                            java.lang.String r8 = r9.toString()
                            one.me.sdk.uikit.common.button.OneMeButton r2 = r1.o0()
                            gp2 r3 = r1.q0()
                            r3.getClass()
                            boolean r4 = defpackage.h0e.c0(r8)
                            r5 = 1
                            r4 = r4 ^ r5
                            if (r4 == 0) goto L4f
                            int r8 = r8.length()
                            xzc r3 = r3.o
                            vqc r3 = (defpackage.vqc) r3
                            r3.getClass()
                            ru.ok.tamtam.android.prefs.PmsKey r4 = ru.ok.tamtam.android.prefs.PmsKey.f70maxthemelength
                            r6 = 200(0xc8, float:2.8E-43)
                            long r6 = (long) r6
                            long r3 = r3.o(r4, r6)
                            int r3 = (int) r3
                            if (r8 > r3) goto L4f
                            goto L50
                        L4f:
                            r5 = 0
                        L50:
                            r2.setEnabled(r5)
                            gp2 r8 = r1.q0()
                            java.lang.String r9 = r9.toString()
                            java.lang.CharSequence r9 = defpackage.h0e.B0(r9)
                            java.lang.String r9 = r9.toString()
                            r8.K0 = r9
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.qo2.invoke(java.lang.Object):java.lang.Object");
                    }
                });
                return mdaVar;
            case 6:
                k77[] k77VarArr7 = ChatTitleIconScreen.D0;
                xe4 xe4Var = new xe4(chatTitleIconScreen.getContext());
                xe4Var.setId(kca.g);
                re3 re3Var = new re3(0, -2);
                float f4 = 12;
                re3Var.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f4));
                re3Var.setMarginEnd(a24.X(f4 * dh4.c().getDisplayMetrics().density));
                xe4Var.setLayoutParams(re3Var);
                xe4Var.setMaxCount(((vqc) ((xzc) chatTitleIconScreen.b.getValue())).p());
                xe4Var.setHint(new hge(lca.p));
                xe4Var.setText(chatTitleIconScreen.q0().L0);
                xe4Var.setBackgroundColorAttr(Integer.valueOf(j9a.a));
                xe4Var.setHintColorAttr(j9a.M);
                urd.B(new z9(i5, continuation, 5), xe4Var);
                xe4Var.x0.addTextChangedListener(new ae1(new u16() { // from class: qo2
                    @Override // defpackage.u16
                    public final Object invoke(Object v) {
                        /*
                            this = this;
                            jue r0 = defpackage.jue.a
                            one.me.startconversation.chattitleicon.ChatTitleIconScreen r1 = r1
                            int r8 = r2
                            switch(r8) {
                                case 0: goto L1c;
                                default: goto L9;
                            }
                        L9:
                            java.lang.String r9 = (java.lang.String) r9
                            k77[] r8 = one.me.startconversation.chattitleicon.ChatTitleIconScreen.D0
                            gp2 r8 = r1.q0()
                            java.lang.CharSequence r9 = defpackage.h0e.B0(r9)
                            java.lang.String r9 = r9.toString()
                            r8.L0 = r9
                            return r0
                        L1c:
                            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
                            k77[] r8 = one.me.startconversation.chattitleicon.ChatTitleIconScreen.D0
                            java.lang.String r8 = r9.toString()
                            one.me.sdk.uikit.common.button.OneMeButton r2 = r1.o0()
                            gp2 r3 = r1.q0()
                            r3.getClass()
                            boolean r4 = defpackage.h0e.c0(r8)
                            r5 = 1
                            r4 = r4 ^ r5
                            if (r4 == 0) goto L4f
                            int r8 = r8.length()
                            xzc r3 = r3.o
                            vqc r3 = (defpackage.vqc) r3
                            r3.getClass()
                            ru.ok.tamtam.android.prefs.PmsKey r4 = ru.ok.tamtam.android.prefs.PmsKey.f70maxthemelength
                            r6 = 200(0xc8, float:2.8E-43)
                            long r6 = (long) r6
                            long r3 = r3.o(r4, r6)
                            int r3 = (int) r3
                            if (r8 > r3) goto L4f
                            goto L50
                        L4f:
                            r5 = 0
                        L50:
                            r2.setEnabled(r5)
                            gp2 r8 = r1.q0()
                            java.lang.String r9 = r9.toString()
                            java.lang.CharSequence r9 = defpackage.h0e.B0(r9)
                            java.lang.String r9 = r9.toString()
                            r8.K0 = r9
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.qo2.invoke(java.lang.Object):java.lang.Object");
                    }
                }, 2, xe4Var));
                return xe4Var;
            default:
                k77[] k77VarArr8 = ChatTitleIconScreen.D0;
                OneMeButton oneMeButton = new OneMeButton(chatTitleIconScreen.getContext(), null);
                oneMeButton.setId(kca.e);
                re3 re3Var2 = new re3(0, -2);
                float f5 = 12;
                re3Var2.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f5));
                re3Var2.setMarginEnd(a24.X(dh4.c().getDisplayMetrics().density * f5));
                ((ViewGroup.MarginLayoutParams) re3Var2).bottomMargin = a24.X(f5 * dh4.c().getDisplayMetrics().density);
                oneMeButton.setLayoutParams(re3Var2);
                int iOrdinal5 = chatTitleIconScreen.p0().ordinal();
                if (iOrdinal5 == 0) {
                    i4 = lca.l;
                } else {
                    if (iOrdinal5 != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i4 = lca.m;
                }
                oneMeButton.setText(i4);
                oneMeButton.setSize(v0a.c);
                oneMeButton.setMode(u0a.a);
                oneMeButton.setAppearance(s0a.o);
                gp2 gp2VarQ0 = chatTitleIconScreen.q0();
                String str = chatTitleIconScreen.q0().K0;
                gp2VarQ0.getClass();
                if (!h0e.c0(str)) {
                    int length = str.length();
                    vqc vqcVar2 = (vqc) gp2VarQ0.o;
                    vqcVar2.getClass();
                    if (length <= ((int) vqcVar2.o(PmsKey.f70maxthemelength, 200))) {
                        z = true;
                    }
                }
                oneMeButton.setEnabled(z);
                a24.Z(oneMeButton, 300L, new View.OnClickListener() { // from class: ro2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        String strY;
                        str = null;
                        final String str2 = null;
                        ChatTitleIconScreen chatTitleIconScreen2 = chatTitleIconScreen;
                        switch (i6) {
                            case 0:
                                k77[] k77VarArr62 = ChatTitleIconScreen.D0;
                                bm3.p(chatTitleIconScreen2);
                                chatTitleIconScreen2.q0().getClass();
                                List listB = p23.B(new kc3(kca.b, new hge(lca.j), 3, false), new kc3(kca.c, new hge(lca.k), 3, false), new kc3(kca.a, new hge(lca.i), 2, false));
                                k77[] k77VarArr72 = BottomSheetWidget.B0;
                                jc3 jc3VarC = rf0.c(lca.h, 6, null);
                                Iterator it = listB.iterator();
                                while (it.hasNext()) {
                                    jc3VarC.a((kc3) it.next());
                                }
                                ConfirmationBottomSheet confirmationBottomSheetE = jc3VarC.e();
                                confirmationBottomSheetE.setTargetController(chatTitleIconScreen2);
                                rr3 parentController = chatTitleIconScreen2;
                                while (parentController.getParentController() != null) {
                                    parentController = parentController.getParentController();
                                }
                                ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                                sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
                                confirmationBottomSheetE.y0(chatTitleIconScreen2);
                                if (sgcVarS != null) {
                                    vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                                    rf0.k(false, vgcVar, true, "BottomSheetWidget");
                                    sgcVarS.G(vgcVar);
                                    return;
                                }
                                return;
                            default:
                                k77[] k77VarArr82 = ChatTitleIconScreen.D0;
                                bm3.p(chatTitleIconScreen2);
                                chatTitleIconScreen2.o0().setProgressEnabled(true);
                                gp2 gp2VarQ02 = chatTitleIconScreen2.q0();
                                int iOrdinal42 = gp2VarQ02.c.ordinal();
                                if (iOrdinal42 != 0) {
                                    if (iOrdinal42 != 1) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    gp2VarQ02.H0.o1(gp2VarQ02, gp2.M0[0], taf.n(gp2VarQ02, ((n3a) ((pae) gp2VarQ02.Z.getValue())).b(), null, new ep2(gp2VarQ02, null), 2));
                                    return;
                                }
                                final t52 t52Var = (t52) gp2VarQ02.x0.getValue();
                                final List listF0 = cs.f0(gp2VarQ02.b);
                                final String str22 = gp2VarQ02.K0;
                                String str3 = ((zo2) gp2VarQ02.C0.getValue()).b;
                                if (str3 != null && (strY = at7.y(str3)) != null) {
                                    str2 = strY;
                                }
                                zx1 zx1Var = new zx1(13, gp2VarQ02);
                                t52Var.getClass();
                                Callable callable = new Callable() { // from class: r52
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        t52 t52Var2 = t52Var;
                                        t52Var2.getClass();
                                        StringBuilder sb = new StringBuilder("createMultiChat, contacts.size() = ");
                                        List list = listF0;
                                        sb.append(list.size());
                                        udd.q("t52", sb.toString());
                                        n62 n62Var = n62.b;
                                        String str4 = str2;
                                        String str5 = str22;
                                        i22 i22VarB = t52Var2.b(n62Var, list, str5, str4);
                                        r00 r00Var = new r00();
                                        r00Var.a = s00.b;
                                        r00Var.l = 3;
                                        r00Var.c = list;
                                        r00Var.d = str5;
                                        ((luf) t52Var2.w.get()).a(new h0d(new g0d(i22VarB.a, r00Var.a(), 1), (byte) 0));
                                        return i22VarB;
                                    }
                                };
                                qmc qmcVarB = cnc.b();
                                wwc wwcVar = tic.a;
                                new mv9(1, new sic(0, callable)).m(qmcVarB).i(t52Var.u).k(new pn1(zx1Var, 2, new lpa(15)));
                                return;
                        }
                    }
                });
                return oneMeButton;
        }
    }
}
