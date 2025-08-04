package one.me.messages.list.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a09;
import defpackage.a19;
import defpackage.a7a;
import defpackage.afa;
import defpackage.am7;
import defpackage.an8;
import defpackage.b;
import defpackage.b09;
import defpackage.b19;
import defpackage.bm3;
import defpackage.bo8;
import defpackage.c19;
import defpackage.c3d;
import defpackage.c4f;
import defpackage.c78;
import defpackage.c7a;
import defpackage.c7e;
import defpackage.ck5;
import defpackage.cn0;
import defpackage.cs;
import defpackage.cx8;
import defpackage.d04;
import defpackage.d09;
import defpackage.d19;
import defpackage.d2b;
import defpackage.da9;
import defpackage.dcf;
import defpackage.ded;
import defpackage.dzb;
import defpackage.e07;
import defpackage.e09;
import defpackage.e19;
import defpackage.e3;
import defpackage.eq6;
import defpackage.er7;
import defpackage.eu0;
import defpackage.ez3;
import defpackage.f03;
import defpackage.f0c;
import defpackage.f29;
import defpackage.f6c;
import defpackage.g09;
import defpackage.g37;
import defpackage.gp0;
import defpackage.grd;
import defpackage.gsc;
import defpackage.gz8;
import defpackage.gza;
import defpackage.h0e;
import defpackage.h87;
import defpackage.hba;
import defpackage.hc9;
import defpackage.hg9;
import defpackage.hge;
import defpackage.hhd;
import defpackage.hp0;
import defpackage.hr1;
import defpackage.ht0;
import defpackage.hw4;
import defpackage.hwf;
import defpackage.hz8;
import defpackage.i03;
import defpackage.i22;
import defpackage.ig6;
import defpackage.ij5;
import defpackage.ik5;
import defpackage.inc;
import defpackage.ix8;
import defpackage.j09;
import defpackage.je6;
import defpackage.jge;
import defpackage.jjd;
import defpackage.jr;
import defpackage.js5;
import defpackage.js8;
import defpackage.k09;
import defpackage.k0c;
import defpackage.k77;
import defpackage.kc3;
import defpackage.khb;
import defpackage.ky8;
import defpackage.l09;
import defpackage.l7c;
import defpackage.l83;
import defpackage.lc3;
import defpackage.lg7;
import defpackage.lma;
import defpackage.lp;
import defpackage.lv1;
import defpackage.lx8;
import defpackage.m09;
import defpackage.m7c;
import defpackage.mib;
import defpackage.n09;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.n64;
import defpackage.nl0;
import defpackage.nma;
import defpackage.nx8;
import defpackage.nyd;
import defpackage.o09;
import defpackage.o0e;
import defpackage.o4a;
import defpackage.o62;
import defpackage.o6a;
import defpackage.ob7;
import defpackage.oma;
import defpackage.opb;
import defpackage.p09;
import defpackage.phc;
import defpackage.pyd;
import defpackage.q09;
import defpackage.q23;
import defpackage.q50;
import defpackage.qk8;
import defpackage.r09;
import defpackage.r7e;
import defpackage.rp0;
import defpackage.ru3;
import defpackage.ryd;
import defpackage.s09;
import defpackage.s16;
import defpackage.ss8;
import defpackage.sya;
import defpackage.t0c;
import defpackage.t97;
import defpackage.taf;
import defpackage.tq3;
import defpackage.tw8;
import defpackage.u09;
import defpackage.u98;
import defpackage.ub7;
import defpackage.udd;
import defpackage.ur7;
import defpackage.uw8;
import defpackage.v40;
import defpackage.v70;
import defpackage.vba;
import defpackage.vhc;
import defpackage.vp0;
import defpackage.vzb;
import defpackage.w09;
import defpackage.w1f;
import defpackage.wb7;
import defpackage.we1;
import defpackage.whc;
import defpackage.wia;
import defpackage.wr3;
import defpackage.wue;
import defpackage.ww4;
import defpackage.wx3;
import defpackage.x09;
import defpackage.x4a;
import defpackage.x54;
import defpackage.x99;
import defpackage.xh0;
import defpackage.xie;
import defpackage.xr3;
import defpackage.xr7;
import defpackage.xs7;
import defpackage.xv8;
import defpackage.y09;
import defpackage.yb7;
import defpackage.yt0;
import defpackage.yya;
import defpackage.zb9;
import defpackage.zoc;
import defpackage.zv;
import defpackage.zz8;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import one.me.messages.list.loader.MessageModel;
import one.me.messages.list.ui.MessagesListWidget;
import one.me.messages.list.ui.recycler.MessagesLayoutManager;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.onechat.reactions.ReactionsViewModel;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0003\u0015\u0016\u0017B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007BQ\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\n\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0006\u0010\u0014¨\u0006\u0018"}, d2 = {"Lone/me/messages/list/ui/MessagesListWidget;", "Lone/me/sdk/arch/Widget;", "Llc3;", "Ltq3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "parentScope", "", ApiProtocol.PARAM_CHAT_ID, "loadMark", "", "", "highlights", "loadMessageId", "", "shouldHighlightMessage", "shouldSkipUnreadDecoration", "(Ljava/lang/String;JJLjava/util/List;JZZLx54;)V", "c78", "d09", "e09", "message-list_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class MessagesListWidget extends Widget implements lc3, tq3 {
    public static final /* synthetic */ k77[] b1 = {new khb(MessagesListWidget.class, "parentScope", "getParentScope-IluPPks()Ljava/lang/String;", 0), c3d.g(m7c.a, MessagesListWidget.class, "selectedMessageIdsForAction", "getSelectedMessageIdsForAction()[J"), new hc9(MessagesListWidget.class, "currentReadMark", "getCurrentReadMark()J"), new hc9(MessagesListWidget.class, "isLastMsgCompletelyVisibleOnDetach", "isLastMsgCompletelyVisibleOnDetach()Z"), new hc9(MessagesListWidget.class, "shouldSkipUnreadDecoration", "getShouldSkipUnreadDecoration()Z"), new khb(MessagesListWidget.class, "recyclerView", "getRecyclerView()Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", 0), new khb(MessagesListWidget.class, "scrollButtonsContainer", "getScrollButtonsContainer()Lone/me/messages/list/ui/view/scroll/ScrollButtonsContainer;", 0), new hc9(MessagesListWidget.class, "contextMenuJob", "getContextMenuJob()Lkotlinx/coroutines/Job;"), new khb(MessagesListWidget.class, "messagesListRecyclerViewAnalyticsListener", "getMessagesListRecyclerViewAnalyticsListener()Lone/me/messages/list/ui/recycler/MessagesListRecyclerViewAnalyticsListener;", 0), new khb(MessagesListWidget.class, "prefetchReactionsScrollListener", "getPrefetchReactionsScrollListener()Lru/ok/onechat/reactions/PrefetchReactionsScrollListener;", 0), new khb(MessagesListWidget.class, "messagesLayoutManager", "getMessagesLayoutManager()Lone/me/messages/list/ui/recycler/MessagesLayoutManager;", 0), new khb(MessagesListWidget.class, "messagesScroller", "getMessagesScroller()Lone/me/messages/list/ui/scroll/MessagesScroller;", 0), new khb(MessagesListWidget.class, "emptyStateContainer", "getEmptyStateContainer()Landroid/widget/FrameLayout;", 0), new khb(MessagesListWidget.class, "reactionEffectsView", "getReactionEffectsView()Lru/ok/onechat/reactions/ui/animation/ReactionEffectsView;", 0)};
    public final t97 A0;
    public final ig6 B0;
    public c7e C0;
    public d19 D0;
    public final uw8 E0;
    public final t97 F0;
    public vp0 G0;
    public final n0c H0;
    public final n0c I0;
    public wue J0;
    public d04 K0;
    public ryd L0;
    public er7 M0;
    public final e3 N0;
    public final nl0 O0;
    public final nl0 P0;
    public final c78 Q0;
    public final d09 R0;
    public final e09 S0;
    public final t97 T0;
    public final w1f U0;
    public final nl0 V0;
    public final nl0 W0;
    public final jr X;
    public final nl0 X0;
    public final jr Y;
    public final nl0 Y0;
    public final t97 Z;
    public ww4 Z0;
    public final String a;
    public vzb a1;
    public final String b;
    public final jr c;
    public final jr o;
    public final sya w0;
    public final t97 x0;
    public final r7e y0;
    public final t97 z0;

    public MessagesListWidget(String str, long j, long j2, List list, long j3, boolean z, boolean z2, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str)), new wia("ARG_CHAT_ID", Long.valueOf(j)), new wia("ARG_LOAD_MARK", Long.valueOf(j2)), new wia("ARG_LOAD_MESSAGE_ID", Long.valueOf(j3)), new wia("ARG_HIGHLIGHTS", list), new wia("ARG_HIGHLIGHT_MESSAGE", Boolean.valueOf(z)), new wia("ARG_SKIP_UNREAD_DECOR", Boolean.valueOf(z2))));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void l0(one.me.messages.list.ui.MessagesListWidget r6, defpackage.jpc r7) {
        /*
            java.lang.String r0 = r6.a
            fn6 r1 = defpackage.udd.e
            if (r1 != 0) goto L7
            goto L21
        L7:
            boolean r2 = r1.c()
            if (r2 == 0) goto L21
            tn7 r2 = defpackage.tn7.X
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Got new scrollState="
            r3.<init>(r4)
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            r4 = 0
            r1.d(r2, r0, r3, r4)
        L21:
            e09 r0 = r6.S0
            one.me.sdk.lists.widgets.EndlessRecyclerView2 r1 = r6.q0()
            boolean r2 = r0.c
            r3 = 0
            if (r2 == 0) goto L2d
            goto L30
        L2d:
            r0.b(r1, r3, r3)
        L30:
            zoc r0 = r6.s0()
            toc r1 = defpackage.toc.a
            int r2 = r7.a
            qoc r0 = r0.d(r1)
            r0.setCounter(r2)
            boolean r0 = r7.b
            if (r0 == 0) goto L4b
            zoc r0 = r6.s0()
            r0.c(r1)
            goto L52
        L4b:
            zoc r0 = r6.s0()
            r0.b(r1)
        L52:
            boolean r0 = r7.c
            toc r1 = defpackage.toc.b
            if (r0 == 0) goto L82
            one.me.sdk.lists.widgets.EndlessRecyclerView2 r0 = r6.q0()
            r2 = 1065353216(0x3f800000, float:1.0)
            int r2 = defpackage.gp0.k(r0, r2)
            int r4 = r0.getChildCount()
            r5 = 1
            int r4 = r4 - r5
            android.view.View r0 = r0.getChildAt(r4)
            if (r0 != 0) goto L70
        L6e:
            r0 = r3
            goto L77
        L70:
            int r0 = androidx.recyclerview.widget.RecyclerView.R(r0)
            if (r0 != r2) goto L6e
            r0 = r5
        L77:
            r0 = r0 ^ r5
            if (r0 == 0) goto L82
            zoc r0 = r6.s0()
            r0.c(r1)
            goto L89
        L82:
            zoc r0 = r6.s0()
            r0.b(r1)
        L89:
            ipc r0 = r7.d
            toc r1 = defpackage.toc.c
            if (r0 != 0) goto L97
            zoc r6 = r6.s0()
            r6.b(r1)
            goto Lba
        L97:
            d09 r0 = r6.R0
            one.me.sdk.lists.widgets.EndlessRecyclerView2 r2 = r6.q0()
            r4 = -1
            r0.a = r4
            r0.b = r4
            r0.b(r2, r3, r3)
            ipc r7 = r7.d
            long r2 = r7.b
            f29 r7 = r6.o0()
            boolean r7 = r7.a(r2)
            if (r7 != 0) goto Lba
            zoc r6 = r6.s0()
            r6.c(r1)
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.messages.list.ui.MessagesListWidget.l0(one.me.messages.list.ui.MessagesListWidget, jpc):void");
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScopeId-IluPPks, reason: from getter */
    public final String getA() {
        return this.b;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        long[] longArray;
        Serializable serializable;
        Serializable serializableD;
        if (((we1) this.z0.getValue()).g(i) || bundle == null || (longArray = bundle.getLongArray("selected.messageIds.Action")) == null) {
            return;
        }
        if (i != a7a.S) {
            t0().I(i, cs.f0(longArray));
            return;
        }
        Long lValueOf = longArray.length == 0 ? null : Long.valueOf(longArray[0]);
        String string = bundle.getString("bot.shareContact.confirm.keyboardId");
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            serializable = ht0.d(bundle, "bot.shareContact.confirm.button", yt0.class);
        } else {
            serializable = bundle.getSerializable("bot.shareContact.confirm.button");
            if (!yt0.class.isInstance(serializable)) {
                serializable = null;
            }
        }
        yt0 yt0Var = (yt0) serializable;
        if (i2 >= 34) {
            serializableD = ht0.d(bundle, "bot.shareContact.confirm.buttonPosition", eu0.class);
        } else {
            Serializable serializable2 = bundle.getSerializable("bot.shareContact.confirm.buttonPosition");
            serializableD = eu0.class.isInstance(serializable2) ? serializable2 : null;
        }
        eu0 eu0Var = (eu0) serializableD;
        zz8 zz8VarT0 = t0();
        zz8VarT0.getClass();
        if (lValueOf == null || string == null || yt0Var == null || eu0Var == null) {
            return;
        }
        zz8VarT0.p1.o1(zz8VarT0, zz8.I1[5], xs7.D(zz8VarT0.a, ((n3a) zz8VarT0.Y).b(), ru3.b, new ky8(zz8VarT0, lValueOf, string, eu0Var, yt0Var, null)));
    }

    public final FrameLayout m0() {
        k77 k77Var = b1[12];
        return (FrameLayout) this.X0.getValue();
    }

    public final MessagesLayoutManager n0() {
        k77 k77Var = b1[10];
        return (MessagesLayoutManager) this.V0.getValue();
    }

    public final f29 o0() {
        k77 k77Var = b1[11];
        return (f29) this.W0.getValue();
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        udd.q(xie.w(this), "lifecycle: onAttach");
        EndlessRecyclerView2 endlessRecyclerView2Q0 = q0();
        vp0 vp0Var = new vp0();
        vp0Var.v(endlessRecyclerView2Q0);
        this.G0 = vp0Var;
        ReactionsViewModel reactionsViewModelQ = p0().q();
        reactionsViewModelQ.getClass();
        udd.q("ru.ok.onechat.reactions.ReactionsViewModel", "runChatSubscribeNotifObserving");
        xs7.E(am7.r(reactionsViewModelQ), ((n64) reactionsViewModelQ.k.getValue()).a, null, new f0c(reactionsViewModelQ, null), 2);
        k77 k77Var = b1[9];
        d2b d2bVar = (d2b) this.P0.getValue();
        List listB = this.E0.b();
        ArrayList arrayList = new ArrayList(q23.H(listB, 10));
        Iterator it = ((ArrayList) listB).iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((MessageModel) it.next()).b));
        }
        d2bVar.getClass();
        Object[] objArr = {String.valueOf(arrayList.size())};
        String str = d2b.n;
        udd.p(str, "setIdsForInvalidate %s", objArr);
        udd.q(str, "clear");
        d2bVar.k.clear();
        d2bVar.f.c();
        zb9 zb9Var = d2bVar.e;
        zb9Var.c();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            zb9Var.a(((Number) it2.next()).longValue());
        }
        d2bVar.g = true;
        k77 k77Var2 = d2b.m[0];
        RecyclerView recyclerView = (RecyclerView) d2bVar.l.b;
        if (recyclerView != null) {
            recyclerView.post(new hg9(d2bVar, 13, recyclerView));
        }
        v40 v40Var = this.w0.b;
        v40Var.Y = true;
        v40Var.d();
        view.postDelayed(new eq6(13, this), 1000L);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onChangeStarted(wr3 wr3Var, xr3 xr3Var) {
        super.onChangeStarted(wr3Var, xr3Var);
        if (xr3Var.a || xr3Var.b || getView() == null) {
            return;
        }
        int iK = gp0.k(q0(), 0.3f);
        Integer numValueOf = Integer.valueOf(iK);
        if (iK == -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            MessageModel messageModelK = this.E0.K(numValueOf.intValue());
            if (messageModelK != null) {
                t0().H(messageModelK);
            }
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        b09 b09Var = new b09(this, 1);
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        b09Var.invoke(frameLayout);
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        xh0 xh0Var = (xh0) ((u98) this.T0.getValue());
        w1f w1fVar = this.U0;
        if (w1fVar != null) {
            xh0Var.g.remove(w1fVar);
        } else {
            xh0Var.getClass();
        }
        vzb vzbVar = this.a1;
        if (vzbVar != null) {
            vzbVar.f.clear();
            vzbVar.e.clear();
            vzbVar.b.b();
        }
        this.a1 = null;
        this.Z0 = null;
        ig6 ig6Var = this.B0;
        ig6Var.c = false;
        ig6Var.d = null;
        ig6Var.b.clear();
        p0().q().f();
        c7e c7eVar = this.C0;
        if (c7eVar == null) {
            c7eVar = null;
        }
        t97 t97Var = c7eVar.F0;
        if (t97Var.a()) {
            ((cn0) c7eVar.y0.getValue()).g(t97Var.getValue());
        }
        d19 d19Var = this.D0;
        if (d19Var == null) {
            d19Var = null;
        }
        d19Var.i(null);
        EndlessRecyclerView2 endlessRecyclerView2Q0 = q0();
        k77 k77Var = b1[8];
        endlessRecyclerView2Q0.q0((cx8) this.O0.getValue());
        n0().I.b();
        ij5 ij5Var = (ij5) this.F0.getValue();
        ij5Var.w0 = false;
        try {
            endlessRecyclerView2Q0.p0(ij5Var);
        } catch (Throwable th) {
            udd.S(ij5.class.getName(), "fail to detach", th);
        }
        ij5Var.x0 = null;
        endlessRecyclerView2Q0.setPager(null);
        wue wueVar = this.J0;
        if (wueVar != null) {
            endlessRecyclerView2Q0.p0(wueVar);
        }
        this.J0 = null;
        ryd rydVar = this.L0;
        if (rydVar != null) {
            l83 l83Var = rydVar.o;
            nyd nydVar = (nyd) l83Var.g;
            if (nydVar != null) {
                ((f6c) l83Var.b).B(nydVar);
            }
            l83Var.g = null;
            pyd pydVar = rydVar.y0;
            if (pydVar != null) {
                rydVar.b.B(pydVar);
            }
            rydVar.y0 = null;
        }
        ryd rydVar2 = this.L0;
        if (rydVar2 != null) {
            endlessRecyclerView2Q0.p0(rydVar2);
        }
        this.L0 = null;
        this.K0 = null;
        endlessRecyclerView2Q0.setAdapter(null);
        endlessRecyclerView2Q0.setDelegate(null);
    }

    @Override // defpackage.rr3
    public final void onDetach(View view) {
        o62 o62Var;
        k77[] k77VarArr = b1;
        k77 k77Var = k77VarArr[4];
        this.Y.b(this, Boolean.FALSE);
        vp0 vp0Var = this.G0;
        if (vp0Var != null) {
            vp0Var.B(q0());
        }
        w1f w1fVar = this.U0;
        w1fVar.e = null;
        w1fVar.o.i(-1);
        v40 v40Var = this.w0.b;
        boolean z = false;
        v40Var.Y = false;
        if (v40Var.X) {
            v40Var.X = false;
            mib mibVar = v40Var.b;
            mibVar.b();
            mibVar.h.remove(v40Var.Z);
        }
        EndlessRecyclerView2 endlessRecyclerView2Q0 = q0();
        int iK = gp0.k(endlessRecyclerView2Q0, 1.0f);
        View childAt = endlessRecyclerView2Q0.getChildAt(endlessRecyclerView2Q0.getChildCount() - 1);
        if (childAt != null && RecyclerView.R(childAt) == iK) {
            z = true;
        }
        k77 k77Var2 = k77VarArr[3];
        this.X.b(this, Boolean.valueOf(z));
        zz8 zz8VarT0 = t0();
        i22 i22Var = (i22) zz8VarT0.r1.a.getValue();
        if (i22Var == null || (o62Var = i22Var.b) == null || o62Var.m <= 0) {
            zz8VarT0.x1.set(true);
        }
    }

    @Override // defpackage.tq3
    public final void onDismiss() {
        k77[] k77VarArr = b1;
        g37 g37Var = (g37) this.N0.T0(this, k77VarArr[7]);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        k77 k77Var = k77VarArr[1];
        this.c.b(this, null);
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        ((we1) this.z0.getValue()).b(i, strArr, iArr);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onUpdateArgs(Bundle bundle, Bundle bundle2) {
        Long lH;
        super.onUpdateArgs(bundle, bundle2);
        boolean z = bundle2.getBoolean("ARG_SKIP_UNREAD_DECOR", false);
        k77 k77Var = b1[4];
        this.Y.b(this, Boolean.valueOf(z));
        Object obj = bundle.get("ARG_LOAD_MESSAGE_ID");
        Object obj2 = bundle2.get("ARG_LOAD_MESSAGE_ID");
        ru3 ru3Var = ru3.b;
        if (obj2 == null || obj2.equals(obj)) {
            Object obj3 = bundle.get("ARG_LOAD_MARK");
            Object obj4 = bundle2.get("ARG_LOAD_MARK");
            if (obj4 == null || hhd.f(obj3, obj4) || (lH = o0e.H(obj4.toString())) == null) {
                return;
            }
            long jLongValue = lH.longValue();
            bundle2.remove("ARG_LOAD_MARK");
            zz8 zz8VarT0 = t0();
            zz8VarT0.K(xs7.D(zz8VarT0.a, zz8VarT0.G0, ru3Var, new hz8(zz8VarT0, jLongValue, null)));
            return;
        }
        Long lH2 = o0e.H(obj2.toString());
        if (lH2 != null) {
            long jLongValue2 = lH2.longValue();
            bundle2.remove("ARG_LOAD_MESSAGE_ID");
            zz8 zz8VarT02 = t0();
            zz8VarT02.getClass();
            zz8VarT02.K(xs7.D(zz8VarT02.a, zz8VarT02.G0, ru3Var, new gz8(zz8VarT02, jLongValue2, null)));
            View view = getView();
            if (view != null) {
                view.post(new q50(this, jLongValue2, 6));
            }
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        t0c t0cVar = t0().u1;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new l09(null, this), 5), getViewLifecycleScope());
        EndlessRecyclerView2 endlessRecyclerView2Q0 = q0();
        k77[] k77VarArr = b1;
        k77 k77Var = k77VarArr[13];
        this.a1 = new vzb(endlessRecyclerView2Q0, (dzb) this.Y0.getValue(), new qk8(4, view));
        ez3.N(new ck5(wx3.e(t0().H1, getViewLifecycleOwner().R(), ob7Var), new c19(null, this), 5), getViewLifecycleScope());
        uw8 uw8Var = this.E0;
        if (uw8Var.j() > 0) {
            o0().b();
        }
        EndlessRecyclerView2 endlessRecyclerView2Q02 = q0();
        k77 k77Var2 = k77VarArr[8];
        endlessRecyclerView2Q02.k((cx8) this.O0.getValue());
        k77 k77Var3 = k77VarArr[9];
        nl0 nl0Var = this.P0;
        d2b d2bVar = (d2b) nl0Var.getValue();
        EndlessRecyclerView2 endlessRecyclerView2Q03 = q0();
        d2bVar.getClass();
        d2bVar.l.o1(d2bVar, d2b.m[0], endlessRecyclerView2Q03);
        EndlessRecyclerView2 endlessRecyclerView2Q04 = q0();
        k77 k77Var4 = k77VarArr[9];
        endlessRecyclerView2Q04.m((d2b) nl0Var.getValue());
        EndlessRecyclerView2 endlessRecyclerView2Q05 = q0();
        afa.a(endlessRecyclerView2Q05, new s09(endlessRecyclerView2Q05, this, 0));
        EndlessRecyclerView2 endlessRecyclerView2Q06 = q0();
        w1f w1fVar = this.U0;
        endlessRecyclerView2Q06.m(w1fVar);
        n0().t1(new a19(this));
        ck5 ck5Var = new ck5(new u09(t0().F1, 0), new b19(null, this), 5);
        xv8 xv8Var = xv8.a;
        e07.B(ez3.J(ck5Var, ((n3a) xv8Var.getDispatchers()).c()), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new ik5(t0().A1, 2), getViewLifecycleOwner().R(), ob7Var), new m09(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(t0().B1, new hp0(2, this, MessagesListWidget.class, "handleNavigationEvents", "handleNavigationEvents(Lone/me/sdk/arch/event/NavigationEvent;)V", 4, 20), 5), getViewLifecycleScope());
        AtomicInteger atomicInteger = new AtomicInteger(0);
        l7c l7cVar = new l7c();
        ez3.N(new ck5(wx3.e(t0().w1, getViewLifecycleOwner().R(), ob7.X), new g09(null, atomicInteger, this, l7cVar), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(r0().c, getViewLifecycleOwner().R(), ob7Var), new n09(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(r0().X, new x09(null, this), 5), getViewLifecycleScope());
        ck5 ck5Var2 = new ck5(r0().w0, new y09(null, this), 5);
        yb7 viewLifecycleScope = getViewLifecycleScope();
        xs7.E(viewLifecycleScope, null, null, new wb7(viewLifecycleScope, new ub7(ck5Var2, null), null), 3);
        ez3.N(new ck5(wx3.e(t0().y1, getViewLifecycleOwner().R(), ob7Var), new o09(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new w09(new ik5(t0().z1, 2), this, 0), getViewLifecycleOwner().R(), ob7Var), new p09(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(p0().q().v, getViewLifecycleOwner().R(), ob7Var), new q09(null, this), 5), getViewLifecycleScope());
        EndlessRecyclerView2 endlessRecyclerView2Q07 = q0();
        x99 x99VarA = t0().A();
        da9 da9Var = new da9(endlessRecyclerView2Q07, uw8Var, x99VarA, r0());
        ez3.N(new ck5(x99VarA.g, new hp0(2, da9Var, da9.class, "handleNewSelectedMessages", "handleNewSelectedMessages(Lone/me/messages/list/ui/multiselection/MultiSelectionLogic$Data;)V", 4, 23), 5), getViewLifecycleScope());
        n0().t1(new j09(this, 1));
        ez3.N(new ck5(wx3.e(((o4a) xv8Var.getAccessor().c(o4a.class)).a, getViewLifecycleOwner().R(), ob7Var), new r09(null, this), 5), getViewLifecycleScope());
        o6a o6aVar = (o6a) ((u98) this.T0.getValue());
        if (w1fVar != null) {
            o6aVar.g.add(w1fVar);
        }
        if (!o6aVar.n.get() || w1fVar == null) {
            return;
        }
        o6aVar.f.post(new b(14, w1fVar));
    }

    public final k0c p0() {
        return (k0c) this.y0.getValue();
    }

    public final EndlessRecyclerView2 q0() {
        return (EndlessRecyclerView2) this.H0.T0(this, b1[5]);
    }

    public final nx8 r0() {
        return (nx8) this.Z.getValue();
    }

    public final zoc s0() {
        return (zoc) this.I0.T0(this, b1[6]);
    }

    public final zz8 t0() {
        return (zz8) this.x0.getValue();
    }

    public final void u0() {
        if (((Boolean) r0().c.a.getValue()).booleanValue()) {
            nx8 nx8VarR0 = r0();
            taf.o(nx8VarR0.x0, ix8.a);
        }
    }

    public final void v0(long j, View view) {
        g37 g37Var;
        zz8 zz8VarT0 = t0();
        grd grdVar = zz8VarT0.s1;
        MessageModel messageModelE = ((tw8) grdVar.getValue()).e(j);
        if (zz8VarT0.A().d()) {
            zz8VarT0.A().e(j);
            return;
        }
        if ((messageModelE != null ? messageModelE.Z : null) == dcf.Y) {
            int size = ((tw8) grdVar.getValue()).c().size();
            kc3 kc3Var = an8.a;
            List listSingletonList = Collections.singletonList(Long.valueOf(j));
            hge hgeVar = new hge(c7a.h0);
            lg7 lg7VarC = hwf.c();
            lg7VarC.add(new kc3(a7a.c, new hge(c7a.g0), 3, false));
            if (size > 1) {
                lg7VarC.add(new kc3(a7a.b, new jge(c7a.f0, cs.g0(new Object[]{Integer.valueOf(size)})), 3, false));
            }
            lg7VarC.add(new kc3(a7a.a, new hge(c7a.e0), 1, false));
            taf.o(zz8VarT0.y1, new ded(listSingletonList, hgeVar, null, hwf.a(lg7VarC)));
            return;
        }
        k77[] k77VarArr = b1;
        k77 k77Var = k77VarArr[1];
        long[] jArr = (long[]) this.c.a(this);
        e3 e3Var = this.N0;
        if (jArr == null || !((g37Var = (g37) e3Var.T0(this, k77VarArr[7])) == null || g37Var.isActive())) {
            lp.K(view, je6.LONG_PRESS);
            e3Var.o1(this, k77VarArr[7], xs7.E(getViewLifecycleScope(), null, ru3.b, new e19(this, j, view, null), 1));
        }
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        int i2;
        hge hgeVar;
        Long lValueOf = bundle != null ? Long.valueOf(bundle.getLong("messages:context_menu:message_id")) : null;
        if (lValueOf == null) {
            k77[] k77VarArr = b1;
            k77 k77Var = k77VarArr[1];
            jr jrVar = this.c;
            long[] jArr = (long[]) jrVar.a(this);
            if (jArr != null) {
                k77 k77Var2 = k77VarArr[1];
                jrVar.b(this, null);
                if (i == a7a.y) {
                    u0();
                    nx8 nx8VarR0 = r0();
                    if (jArr.length == 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    long j = jArr[0];
                    nx8VarR0.getClass();
                    taf.o(nx8VarR0.x0, new lx8(j));
                    return;
                }
                if (i == a7a.B || i == a7a.u) {
                    u0();
                }
                zz8 zz8VarT0 = t0();
                if (jArr.length == 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                long j2 = jArr[0];
                zz8VarT0.getClass();
                zz8VarT0.I(i, Collections.singletonList(Long.valueOf(j2)));
                return;
            }
            return;
        }
        String string = bundle.getString("messages:context_menu:link_url");
        if (string == null) {
            return;
        }
        int i3 = vhc.b;
        t97 t97Var = this.A0;
        if (i != i3) {
            if (i != vhc.f) {
                if (i == vhc.h) {
                    t0().D(string);
                    return;
                }
                return;
            }
            t0().C(string);
            js8 js8VarV = t0().v();
            long jLongValue = lValueOf.longValue();
            if (js8VarV == null) {
                return;
            }
            int iT = hr1.t(bm3.u(string) ? 3 : bm3.v(string) ? 2 : 1);
            if (iT == 0) {
                ((bo8) t97Var.getValue()).a(jLongValue, 1, js8VarV, 3);
                return;
            } else if (iT == 1) {
                ((bo8) t97Var.getValue()).a(jLongValue, 3, js8VarV, 5);
                return;
            } else {
                if (iT != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                ((bo8) t97Var.getValue()).a(jLongValue, 2, js8VarV, 4);
                return;
            }
        }
        hhd.q(getContext(), bm3.u(string) ? h0e.k0(string, "mailto:") : bm3.v(string) ? h0e.k0(string, "tel:") : string);
        if (hhd.y()) {
            int iT2 = hr1.t(bm3.u(string) ? 3 : bm3.v(string) ? 2 : 1);
            if (iT2 == 0) {
                hgeVar = new hge(whc.k);
            } else if (iT2 == 1) {
                hgeVar = new hge(whc.n);
            } else {
                if (iT2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                hgeVar = new hge(whc.l);
            }
            hba hbaVar = new hba(this);
            hbaVar.h(hgeVar);
            hbaVar.f(new vba(phc.n));
            hbaVar.j();
        }
        js8 js8VarV2 = t0().v();
        long jLongValue2 = lValueOf.longValue();
        if (js8VarV2 == null) {
            return;
        }
        bo8 bo8Var = (bo8) t97Var.getValue();
        int iT3 = hr1.t(bm3.u(string) ? 3 : bm3.v(string) ? 2 : 1);
        if (iT3 == 0) {
            i2 = 1;
        } else if (iT3 == 1) {
            i2 = 3;
        } else {
            if (iT3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = 2;
        }
        bo8Var.a(jLongValue2, i2, js8VarV2, 2);
    }

    public MessagesListWidget(final Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = MessagesListWidget.class.getName();
        this.b = "MessagesList";
        jr jrVar = new jr(inc.class, Widget.ARG_SCOPE_ID);
        this.c = new jr(long[].class, null, "selected.messageIds.Action");
        this.o = new jr(Long.class, 0L, "messages:current.read.mark");
        Boolean bool = Boolean.FALSE;
        this.X = new jr(Boolean.class, bool, "is.last.message.completely.visible.on.detach");
        this.Y = new jr(Boolean.class, bool, "ARG_SKIP_UNREAD_DECOR");
        k77 k77Var = b1[0];
        this.Z = m40getSharedViewModelcp94BC8(((inc) jrVar.a(this)).a, nx8.class, null);
        xv8 xv8Var = xv8.a;
        this.w0 = (sya) xv8Var.getAccessor().c(sya.class);
        final int i = 0;
        this.x0 = createViewModelLazy(zz8.class, new js5(27, new s16() { // from class: c09
            @Override // defpackage.s16
            public final Object invoke() {
                lh6 lh6Var;
                MessagesListWidget messagesListWidget = this;
                int i2 = 4;
                Bundle bundle2 = bundle;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = MessagesListWidget.b1;
                        long j = bundle2.getLong("ARG_CHAT_ID");
                        long j2 = bundle2.getLong("ARG_LOAD_MARK");
                        long j3 = bundle2.getLong("ARG_LOAD_MESSAGE_ID");
                        Object obj = bundle2.get("ARG_HIGHLIGHTS");
                        List list = obj instanceof List ? (List) obj : null;
                        if (list == null) {
                            list = hw4.a;
                        }
                        f19 f19Var = new f19(j, j2, j3, list, bundle2.getBoolean("ARG_HIGHLIGHT_MESSAGE"), bundle2.getBoolean("ARG_SKIP_UNREAD_DECOR"));
                        xv8 xv8Var2 = xv8.a;
                        vw8 vw8Var = (vw8) xv8Var2.getAccessor().c(vw8.class);
                        md4 md4Var = md4.REGULAR;
                        vw8Var.getClass();
                        int iOrdinal = md4Var.ordinal();
                        if (iOrdinal == 0) {
                            lh6Var = kk9.x0;
                        } else {
                            if (iOrdinal != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            lh6Var = jk9.x0;
                        }
                        lh6 lh6Var2 = lh6Var;
                        w4 w4Var = vw8Var.a;
                        Context context = (Context) w4Var.c(Context.class);
                        pae paeVar = (pae) w4Var.c(pae.class);
                        r7e r7eVarD = w4Var.d(bv2.class);
                        r7e r7eVarD2 = w4Var.d(b29.class);
                        r7e r7eVarD3 = w4Var.d(n1b.class);
                        r7e r7eVarD4 = w4Var.d(l3a.class);
                        r7e r7eVarD5 = w4Var.d(ap3.class);
                        kd8 kd8Var = new kd8();
                        kd8Var.o = j;
                        kd8Var.a = md4Var;
                        kd8Var.b = lh6Var2;
                        kd8Var.c = new r7e(new zu4(r7eVarD, 21, kd8Var));
                        kd8Var.X = new r7e(new k61(r7eVarD, r7eVarD2, kd8Var, 4));
                        kh6 kh6Var = new kh6(us8.i(j, "MessagesListLoader#"));
                        r7e r7eVar = new r7e(new va2(context, w4Var, 3));
                        r7e r7eVar2 = new r7e(new va2(context, w4Var, 2));
                        mw mwVar = new mw(j, paeVar, md4Var, lh6Var2, r7eVarD, w4Var.d(g15.class), r7eVarD4, r7eVarD2, w4Var.d(n86.class), (aqc) w4Var.c(aqc.class));
                        return new zz8(f19Var, (we1) messagesListWidget.z0.getValue(), new fw(r7eVarD, r7eVarD2, r7eVarD4, w4Var.d(s76.class), j, paeVar, kh6Var, new ew8(j, (tt0) w4Var.c(tt0.class), paeVar), r7eVar, r7eVar2, (ku3) w4Var.c(ku3.class), new d3a(r7eVar, r7eVar2, r7eVarD3, r7eVarD5), kd8Var, mwVar, new tw(j, md4Var, (sce) w4Var.c(sce.class), new nfc(20, r7eVarD), (l92) w4Var.c(l92.class), (r59) w4Var.c(r59.class), mwVar, (aqc) w4Var.c(aqc.class)), (ua3) w4Var.c(ua3.class), 40, 15), new mu7(xv8Var2.getAccessor().d(m0c.class), xv8Var2.getAccessor().d(bv2.class), new rw6((to8) xv8Var2.getAccessor().c(to8.class)), xv8Var2.getAccessor().d(p7a.class), j));
                    default:
                        k77[] k77VarArr2 = MessagesListWidget.b1;
                        return (k0c) messagesListWidget.createViewModelLazy(k0c.class, new js5(26, new i11(bundle2.getLong("ARG_CHAT_ID"), i2))).getValue();
                }
            }
        }));
        final int i2 = 1;
        this.y0 = new r7e(new s16() { // from class: c09
            @Override // defpackage.s16
            public final Object invoke() {
                lh6 lh6Var;
                MessagesListWidget messagesListWidget = this;
                int i22 = 4;
                Bundle bundle2 = bundle;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = MessagesListWidget.b1;
                        long j = bundle2.getLong("ARG_CHAT_ID");
                        long j2 = bundle2.getLong("ARG_LOAD_MARK");
                        long j3 = bundle2.getLong("ARG_LOAD_MESSAGE_ID");
                        Object obj = bundle2.get("ARG_HIGHLIGHTS");
                        List list = obj instanceof List ? (List) obj : null;
                        if (list == null) {
                            list = hw4.a;
                        }
                        f19 f19Var = new f19(j, j2, j3, list, bundle2.getBoolean("ARG_HIGHLIGHT_MESSAGE"), bundle2.getBoolean("ARG_SKIP_UNREAD_DECOR"));
                        xv8 xv8Var2 = xv8.a;
                        vw8 vw8Var = (vw8) xv8Var2.getAccessor().c(vw8.class);
                        md4 md4Var = md4.REGULAR;
                        vw8Var.getClass();
                        int iOrdinal = md4Var.ordinal();
                        if (iOrdinal == 0) {
                            lh6Var = kk9.x0;
                        } else {
                            if (iOrdinal != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            lh6Var = jk9.x0;
                        }
                        lh6 lh6Var2 = lh6Var;
                        w4 w4Var = vw8Var.a;
                        Context context = (Context) w4Var.c(Context.class);
                        pae paeVar = (pae) w4Var.c(pae.class);
                        r7e r7eVarD = w4Var.d(bv2.class);
                        r7e r7eVarD2 = w4Var.d(b29.class);
                        r7e r7eVarD3 = w4Var.d(n1b.class);
                        r7e r7eVarD4 = w4Var.d(l3a.class);
                        r7e r7eVarD5 = w4Var.d(ap3.class);
                        kd8 kd8Var = new kd8();
                        kd8Var.o = j;
                        kd8Var.a = md4Var;
                        kd8Var.b = lh6Var2;
                        kd8Var.c = new r7e(new zu4(r7eVarD, 21, kd8Var));
                        kd8Var.X = new r7e(new k61(r7eVarD, r7eVarD2, kd8Var, 4));
                        kh6 kh6Var = new kh6(us8.i(j, "MessagesListLoader#"));
                        r7e r7eVar = new r7e(new va2(context, w4Var, 3));
                        r7e r7eVar2 = new r7e(new va2(context, w4Var, 2));
                        mw mwVar = new mw(j, paeVar, md4Var, lh6Var2, r7eVarD, w4Var.d(g15.class), r7eVarD4, r7eVarD2, w4Var.d(n86.class), (aqc) w4Var.c(aqc.class));
                        return new zz8(f19Var, (we1) messagesListWidget.z0.getValue(), new fw(r7eVarD, r7eVarD2, r7eVarD4, w4Var.d(s76.class), j, paeVar, kh6Var, new ew8(j, (tt0) w4Var.c(tt0.class), paeVar), r7eVar, r7eVar2, (ku3) w4Var.c(ku3.class), new d3a(r7eVar, r7eVar2, r7eVarD3, r7eVarD5), kd8Var, mwVar, new tw(j, md4Var, (sce) w4Var.c(sce.class), new nfc(20, r7eVarD), (l92) w4Var.c(l92.class), (r59) w4Var.c(r59.class), mwVar, (aqc) w4Var.c(aqc.class)), (ua3) w4Var.c(ua3.class), 40, 15), new mu7(xv8Var2.getAccessor().d(m0c.class), xv8Var2.getAccessor().d(bv2.class), new rw6((to8) xv8Var2.getAccessor().c(to8.class)), xv8Var2.getAccessor().d(p7a.class), j));
                    default:
                        k77[] k77VarArr2 = MessagesListWidget.b1;
                        return (k0c) messagesListWidget.createViewModelLazy(k0c.class, new js5(26, new i11(bundle2.getLong("ARG_CHAT_ID"), i22))).getValue();
                }
            }
        });
        this.z0 = ez3.O(3, new a09(this, 12));
        this.A0 = xv8Var.getAccessor().d(bo8.class);
        ig6 ig6Var = new ig6(xv8Var.getAccessor().d(gsc.class));
        this.B0 = ig6Var;
        ExecutorService executorServiceA = ((x4a) xv8Var.getAccessor().c(x4a.class)).a();
        h87 h87Var = new h87(1, t0(), zz8.class, "onAttachClickAction", "onAttachClickAction(Lone/me/messages/list/ui/view/MessagesAttachAction;)V", 0, 7);
        lv1 lv1Var = new lv1(23, this);
        uw8 uw8Var = new uw8(executorServiceA, new k09(this), h87Var, ig6Var, lv1Var, new rp0(3, this), new ss8(4, this), new a09(this, 0));
        this.E0 = uw8Var;
        this.F0 = ez3.O(3, new a09(this, 1));
        this.H0 = viewBinding(opb.messages_list_recycler_view);
        this.I0 = viewBinding(opb.messages_list_scroll_btn);
        this.N0 = hwf.t();
        this.O0 = binding(new a09(this, 2));
        this.P0 = binding(new a09(this, 3));
        this.Q0 = new c78(this);
        this.R0 = new d09(this);
        this.S0 = new e09(this);
        this.T0 = xv8Var.getAccessor().d(u98.class);
        this.U0 = new w1f(xv8Var.getAccessor().d(yya.class), xv8Var.getAccessor().d(c4f.class), (v70) xv8Var.getAccessor().c(v70.class), xv8Var.getAccessor().d(gza.class), uw8Var, new b09(this, 0), new zv(2, this, MessagesListWidget.class, "onMessageClick", "onMessageClick(JLandroid/view/View;)V", 0, 29));
        this.V0 = binding(new a09(this, 8));
        this.W0 = binding(new a09(this, 9));
        this.X0 = binding(new a09(this, 10));
        this.Y0 = binding(new a09(this, 11));
        xr7 xr7Var = (xr7) xv8Var.getAccessor().c(xr7.class);
        if (((i03) ((f03) xr7Var.b.getValue())).D() != xr7Var.g || xr7Var.i) {
            oma omaVar = oma.CHAT_INIT_TO_RENDER;
            xr7Var.e.k(omaVar, new nma(omaVar, SystemClock.elapsedRealtime()));
            xr7Var.f.put(lma.EVENT_OPEN_CHAT, xs7.E(xr7Var.d, null, null, new ur7(xr7Var, null), 3));
        }
    }

    public /* synthetic */ MessagesListWidget(String str, long j, long j2, List list, long j3, boolean z, boolean z2, int i, x54 x54Var) {
        this(str, j, (i & 4) != 0 ? 0L : j2, (i & 8) != 0 ? hw4.a : list, (i & 16) != 0 ? 0L : j3, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2, null);
    }
}
