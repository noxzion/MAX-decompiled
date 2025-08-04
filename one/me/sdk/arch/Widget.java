package one.me.sdk.arch;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.ax2;
import defpackage.az1;
import defpackage.bz2;
import defpackage.ck5;
import defpackage.crf;
import defpackage.drf;
import defpackage.ds3;
import defpackage.ek8;
import defpackage.erf;
import defpackage.ez3;
import defpackage.fn6;
import defpackage.frf;
import defpackage.grf;
import defpackage.hhd;
import defpackage.hrf;
import defpackage.i26;
import defpackage.im;
import defpackage.irf;
import defpackage.j06;
import defpackage.jc9;
import defpackage.jr;
import defpackage.jue;
import defpackage.kcc;
import defpackage.ljc;
import defpackage.ml0;
import defpackage.mrf;
import defpackage.n0c;
import defpackage.nc7;
import defpackage.nl0;
import defpackage.o63;
import defpackage.ob7;
import defpackage.odc;
import defpackage.pc7;
import defpackage.pj5;
import defpackage.q6e;
import defpackage.rf0;
import defpackage.rnc;
import defpackage.rr3;
import defpackage.s16;
import defpackage.saf;
import defpackage.sgc;
import defpackage.sy6;
import defpackage.t97;
import defpackage.taf;
import defpackage.tn7;
import defpackage.u16;
import defpackage.udd;
import defpackage.un7;
import defpackage.upb;
import defpackage.wn6;
import defpackage.wr3;
import defpackage.wx3;
import defpackage.x54;
import defpackage.xaf;
import defpackage.xie;
import defpackage.xr3;
import defpackage.xs7;
import defpackage.yb7;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import one.me.sdk.arch.internal.BinderNotFoundValueException;

@Metadata(d1 = {"\u0000®\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b*\u0002\u0090\u0001\b&\u0018\u0000 ª\u00012\u00020\u0001:\u0002«\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0004¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010&\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0015¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(H\u0015¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(H\u0015¢\u0006\u0004\b,\u0010+J5\u00102\u001a\b\u0012\u0004\u0012\u00028\u000001\"\n\b\u0000\u0010.\u0018\u0001*\u00020-2\u000e\b\b\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/H\u0087\bø\u0001\u0000¢\u0006\u0004\b2\u00103J?\u00109\u001a\b\u0012\u0004\u0012\u00028\u000001\"\n\b\u0000\u0010.\u0018\u0001*\u00020-2\u0006\u00105\u001a\u0002042\u0010\b\n\u00106\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010/H\u0087\bø\u0001\u0000¢\u0006\u0004\b7\u00108J;\u0010>\u001a\b\u0012\u0004\u0012\u00028\u000001\"\b\b\u0000\u0010.*\u00020-2\f\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000:2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0/H\u0001¢\u0006\u0004\b>\u0010?JG\u0010B\u001a\b\u0012\u0004\u0012\u00028\u000001\"\b\b\u0000\u0010.*\u00020-2\u0006\u00105\u001a\u0002042\f\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000:2\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010/H\u0001¢\u0006\u0004\b@\u0010AJ%\u0010E\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010C*\u00020\u000b2\b\b\u0001\u0010D\u001a\u00020\u0004H\u0004¢\u0006\u0004\bE\u0010FJ/\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000H\"\b\b\u0000\u0010G*\u00020\u000b2\b\b\u0001\u0010D\u001a\u00020\u0004H\u0004¢\u0006\u0004\bI\u0010JJ-\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000M\"\b\b\u0000\u0010G*\u00020K2\f\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000/H\u0004¢\u0006\u0004\bN\u0010OJ=\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020R0H2\b\b\u0001\u0010P\u001a\u00020\u00042\u0016\b\u0002\u0010S\u001a\u0010\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020\u0012\u0018\u00010QH\u0004¢\u0006\u0004\bT\u0010UJ%\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020V0H2\b\b\u0001\u0010P\u001a\u00020\u0004H\u0004¢\u0006\u0004\bW\u0010JJS\u0010^\u001a\u00020\u0012\"\u0004\b\u0000\u0010G*\b\u0012\u0004\u0012\u00028\u00000X2\b\b\u0002\u0010Z\u001a\u00020Y2$\b\u0004\u0010]\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\\\u0012\u0006\u0012\u0004\u0018\u00010K0[H\u0084\bø\u0001\u0000¢\u0006\u0004\b^\u0010_J.\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000c\"\u0006\b\u0000\u0010G\u0018\u00012\u0006\u0010a\u001a\u00020`2\u0006\u0010b\u001a\u00028\u0000H\u0084\b¢\u0006\u0004\b\u0003\u0010dJ&\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000c\"\u0006\b\u0000\u0010G\u0018\u00012\u0006\u0010a\u001a\u00020`H\u0084\b¢\u0006\u0004\b\u0003\u0010eJ)\u0010g\u001a\u00020\u00122\u0014\b\u0004\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00120QH\u0084\bø\u0001\u0000¢\u0006\u0004\bg\u0010hJ\u000f\u0010j\u001a\u0004\u0018\u00010i¢\u0006\u0004\bj\u0010kJ\u0019\u0010n\u001a\u0004\u0018\u00010\u00002\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\bl\u0010mJ\u0017\u0010p\u001a\u00020\u00122\u0006\u0010o\u001a\u00020\u0001H\u0002¢\u0006\u0004\bp\u0010qR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010rR\u001a\u0010t\u001a\u00020s8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR&\u0010z\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020y0x8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R\u001b\u00105\u001a\u0002048\u0016X\u0096\u0004¢\u0006\r\n\u0004\b5\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R \u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R \u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R \u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0016X\u0096D¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008c\u0001\u0010\u008e\u0001R\u0016\u0010\u008f\u0001\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010~R\u0018\u0010\u0091\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\"\u0010\u0094\u0001\u001a\u00030\u0093\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u0012\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001f\u0010\u009b\u0001\u001a\u00020i8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0005\b\u009a\u0001\u0010kR\u0015\u0010\u009f\u0001\u001a\u00030\u009c\u00018F¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0015\u0010£\u0001\u001a\u00030 \u00018F¢\u0006\b\u001a\u0006\b¡\u0001\u0010¢\u0001R\u0015\u0010§\u0001\u001a\u00030¤\u00018F¢\u0006\b\u001a\u0006\b¥\u0001\u0010¦\u0001R\u0015\u0010©\u0001\u001a\u00030 \u00018F¢\u0006\b\u001a\u0006\b¨\u0001\u0010¢\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006¬\u0001"}, d2 = {"Lone/me/sdk/arch/Widget;", "Lrr3;", "Landroid/os/Bundle;", "args", "", "layoutRes", "<init>", "(Landroid/os/Bundle;I)V", "Lim;", "requireActivity", "()Lim;", "Landroid/view/View;", "requireView", "()Landroid/view/View;", "Landroid/content/res/Resources;", "requireResources", "()Landroid/content/res/Resources;", "newArgs", "Ljue;", "updateArgs", "(Landroid/os/Bundle;)V", "oldArgs", "onUpdateArgs", "(Landroid/os/Bundle;Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "savedViewState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;)V", "Lwr3;", "changeHandler", "Lxr3;", "changeType", "onChangeStarted", "(Lwr3;Lxr3;)V", "Landroid/app/Activity;", "activity", "onActivityResumed", "(Landroid/app/Activity;)V", "onActivityPaused", "Ltaf;", "VM", "Lkotlin/Function0;", "vmProducer", "Lt97;", "viewModel", "(Ls16;)Lt97;", "Linc;", "scopeId", "defaultFactory", "sharedViewModel-qk3jasM", "(Ljava/lang/String;Ls16;)Lt97;", "sharedViewModel", "Ljava/lang/Class;", "viewModelClass", "Lsaf;", "factoryProducer", "createViewModelLazy", "(Ljava/lang/Class;Ls16;)Lt97;", "getSharedViewModel-cp94BC8", "(Ljava/lang/String;Ljava/lang/Class;Ls16;)Lt97;", "getSharedViewModel", "V", "id", "findViewById", "(I)Landroid/view/View;", "T", "Ln0c;", "viewBinding", "(I)Ln0c;", "", "bindAction", "Lnl0;", "binding", "(Ls16;)Lnl0;", "containerId", "Lkotlin/Function1;", "Lsgc;", "routerBuilder", "childRouter", "(ILu16;)Ln0c;", "Lax2;", "childSlotRouter", "Lpj5;", "Lob7;", "minActiveState", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "collectInViewScope", "(Lpj5;Lob7;Li26;)V", "", "key", "defaultValue", "Ljr;", "(Ljava/lang/String;Ljava/lang/Object;)Ljr;", "(Ljava/lang/String;)Ljr;", "action", "doActionIfRootExist", "(Lu16;)V", "Laz1;", "addIfNeedChildWidgetContainer", "()Laz1;", "findWidgetByScopeId-iP7A0G4", "(Ljava/lang/String;)Lone/me/sdk/arch/Widget;", "findWidgetByScopeId", "controller", "finalizeCleanActions", "(Lrr3;)V", "I", "Lmrf;", "viewModelStore", "Lmrf;", "getViewModelStore$arch_release", "()Lmrf;", "Ljc9;", "Lbz2;", "cleanActions", "Ljc9;", "getCleanActions$arch_release", "()Ljc9;", "Ljava/lang/String;", "getScopeId-IluPPks", "()Ljava/lang/String;", "Lsy6;", "insetsConfig", "Lsy6;", "getInsetsConfig", "()Lsy6;", "Lrnc;", "screenDelegate", "Lrnc;", "getScreenDelegate", "()Lrnc;", "", "isDialog", "Z", "()Z", "tag", "irf", "internalLifecycleListener", "Lirf;", "Lds3;", "_viewLifecycleOwner", "Lds3;", "get_viewLifecycleOwner$annotations", "()V", "childWidgetContainer$delegate", "Lt97;", "getChildWidgetContainer", "childWidgetContainer", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "Lyb7;", "getLifecycleScope", "()Lyb7;", "lifecycleScope", "Lnc7;", "getViewLifecycleOwner", "()Lnc7;", "viewLifecycleOwner", "getViewLifecycleScope", "viewLifecycleScope", "Companion", "frf", "arch_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public abstract class Widget extends rr3 {
    public static final String ARG_SCOPE_ID = "arg_key_scope_id";
    public static final frf Companion = new frf();
    private static final AtomicInteger allocationsCount = new AtomicInteger(0);
    private ds3 _viewLifecycleOwner;

    /* renamed from: childWidgetContainer$delegate, reason: from kotlin metadata */
    private final t97 childWidgetContainer;
    private final jc9 cleanActions;
    private final sy6 insetsConfig;
    private final irf internalLifecycleListener;
    private final boolean isDialog;
    private final int layoutRes;
    private final String scopeId;
    private final rnc screenDelegate;
    private final String tag;
    private final mrf viewModelStore;

    public Widget() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object binding$lambda$8(s16 s16Var, Object obj) {
        return s16Var.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jue binding$lambda$9(Widget widget, Object obj, bz2 bz2Var) {
        jc9 jc9Var = widget.cleanActions;
        int iE = jc9Var.e(obj);
        if (iE < 0) {
            iE = ~iE;
        }
        Object[] objArr = jc9Var.c;
        Object obj2 = objArr[iE];
        jc9Var.b[iE] = obj;
        objArr[iE] = bz2Var;
        return jue.a;
    }

    public static /* synthetic */ n0c childRouter$default(Widget widget, int i, u16 u16Var, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: childRouter");
        }
        if ((i2 & 2) != 0) {
            u16Var = null;
        }
        return widget.childRouter(i, u16Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final sgc childRouter$lambda$10(Widget widget, int i, u16 u16Var, sgc sgcVar) {
        ViewGroup viewGroup = (ViewGroup) widget.requireView().findViewById(i);
        if (u16Var == null) {
            return widget.getChildRouter(viewGroup);
        }
        sgc childRouter = widget.getChildRouter(viewGroup);
        u16Var.invoke(childRouter);
        return childRouter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ax2 childSlotRouter$lambda$11(Widget widget, int i, ax2 ax2Var) {
        return new ax2(widget.getChildRouter((ViewGroup) widget.requireView().findViewById(i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final az1 childWidgetContainer_delegate$lambda$13(Widget widget) {
        az1 az1Var = new az1(widget.getContext());
        az1Var.setId(upb.arch_child_widget_wrapper_id);
        return az1Var;
    }

    public static void collectInViewScope$default(Widget widget, pj5 pj5Var, ob7 ob7Var, i26 i26Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collectInViewScope");
        }
        if ((i & 1) != 0) {
            ob7Var = ob7.o;
        }
        ez3.N(new ck5(wx3.e(pj5Var, widget.getViewLifecycleOwner().R(), ob7Var), new grf(i26Var, null), 5), widget.getViewLifecycleScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finalizeCleanActions(rr3 controller) {
        long[] jArr;
        long[] jArr2;
        int i;
        if (this.cleanActions.h()) {
            return;
        }
        String strW = xie.w(controller);
        fn6 fn6Var = udd.e;
        Object obj = null;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, strW, wn6.h(getCleanActions().e, "view detached, call onFinalize for clean actions "), null);
        }
        jc9 jc9Var = this.cleanActions;
        Object[] objArr = jc9Var.c;
        long[] jArr3 = jc9Var.a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr3[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((255 & j) < 128) {
                            ml0 ml0Var = (ml0) ((bz2) objArr[(i2 << 3) + i5]);
                            if (!ml0Var.a) {
                                nl0 nl0Var = ml0Var.b;
                                nl0Var.X = new WeakReference(nl0Var.o);
                                nl0Var.o = obj;
                                ml0Var.a = true;
                            }
                            String strH = rf0.h("Binder_", xie.w(ml0Var.c));
                            nl0 nl0Var2 = ml0Var.b;
                            fn6 fn6Var2 = udd.e;
                            if (fn6Var2 != null && fn6Var2.c()) {
                                tn7 tn7Var = tn7.X;
                                WeakReference weakReference = nl0Var2.X;
                                jArr2 = jArr3;
                                fn6Var2.d(tn7Var, strH, "onFinalize " + weakReference + "/" + (weakReference != null ? weakReference.get() : obj), null);
                            } else {
                                jArr2 = jArr3;
                            }
                            WeakReference weakReference2 = ml0Var.b.X;
                            if (weakReference2 != null) {
                                weakReference2.clear();
                            }
                            obj = null;
                            ml0Var.b.X = null;
                            i = 8;
                        } else {
                            jArr2 = jArr3;
                            i = i3;
                        }
                        j >>= i;
                        i5++;
                        i3 = i;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                jArr3 = jArr;
            }
        }
        this.cleanActions.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x001f, code lost:
    
        r0 = null;
     */
    /* renamed from: findWidgetByScopeId-iP7A0G4, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final one.me.sdk.arch.Widget m37findWidgetByScopeIdiP7A0G4(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = ""
            boolean r0 = defpackage.hhd.f(r4, r0)
            r1 = 0
            if (r0 == 0) goto La
            return r1
        La:
            java.lang.String r0 = "default"
            boolean r0 = defpackage.hhd.f(r4, r0)
            if (r0 == 0) goto L13
            return r3
        L13:
            rr3 r0 = r3.getParentController()
            boolean r2 = r0 instanceof one.me.sdk.arch.Widget
            if (r2 == 0) goto L1e
            one.me.sdk.arch.Widget r0 = (one.me.sdk.arch.Widget) r0
            goto L1f
        L1e:
            r0 = r1
        L1f:
            if (r0 == 0) goto L36
            java.lang.String r2 = r0.getB()
            boolean r2 = defpackage.hhd.f(r2, r4)
            if (r2 != 0) goto L36
            rr3 r0 = r0.getParentController()
            boolean r2 = r0 instanceof one.me.sdk.arch.Widget
            if (r2 == 0) goto L1e
            one.me.sdk.arch.Widget r0 = (one.me.sdk.arch.Widget) r0
            goto L1f
        L36:
            rr3 r3 = r3.getTargetController()
            boolean r2 = r3 instanceof one.me.sdk.arch.Widget
            if (r2 == 0) goto L41
            one.me.sdk.arch.Widget r3 = (one.me.sdk.arch.Widget) r3
            goto L42
        L41:
            r3 = r1
        L42:
            if (r0 != 0) goto L55
            if (r3 == 0) goto L4a
            java.lang.String r1 = r3.getB()
        L4a:
            if (r1 != 0) goto L4e
            r4 = 0
            goto L52
        L4e:
            boolean r4 = defpackage.hhd.f(r1, r4)
        L52:
            if (r4 == 0) goto L55
            r0 = r3
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.sdk.arch.Widget.m37findWidgetByScopeIdiP7A0G4(java.lang.String):one.me.sdk.arch.Widget");
    }

    private final az1 getChildWidgetContainer() {
        return (az1) this.childWidgetContainer.getValue();
    }

    /* renamed from: getSharedViewModel-cp94BC8$default, reason: not valid java name */
    public static /* synthetic */ t97 m38getSharedViewModelcp94BC8$default(Widget widget, String str, Class cls, s16 s16Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSharedViewModel-cp94BC8");
        }
        if ((i & 4) != 0) {
            s16Var = null;
        }
        return widget.m40getSharedViewModelcp94BC8(str, cls, s16Var);
    }

    private static /* synthetic */ void get_viewLifecycleOwner$annotations() {
    }

    /* renamed from: sharedViewModel-qk3jasM$default, reason: not valid java name */
    public static /* synthetic */ t97 m39sharedViewModelqk3jasM$default(Widget widget, String str, s16 s16Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sharedViewModel-qk3jasM");
        }
        hhd.M();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View viewBinding$lambda$5(Widget widget, int i, View view) {
        Object kccVar;
        if (view != null) {
        }
        try {
            return widget.requireView().findViewById(i);
        } catch (Throwable th) {
            try {
                kccVar = widget.getContext().getResources().getResourceName(i);
            } catch (Throwable th2) {
                kccVar = new kcc(th2);
            }
            Object objH = wn6.h(i, "#");
            if (kccVar instanceof kcc) {
                kccVar = objH;
            }
            throw new BinderNotFoundValueException(rf0.h("could not find view ", (String) kccVar), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jue viewBinding$lambda$6(Widget widget, View view, bz2 bz2Var) {
        jc9 jc9Var = widget.cleanActions;
        int iE = jc9Var.e(view);
        if (iE < 0) {
            iE = ~iE;
        }
        Object[] objArr = jc9Var.c;
        Object obj = objArr[iE];
        jc9Var.b[iE] = view;
        objArr[iE] = bz2Var;
        return jue.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean viewBinding$lambda$7(Widget widget, View view) {
        return view.getParent() == widget.getView();
    }

    public final az1 addIfNeedChildWidgetContainer() {
        View view = getView();
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null) {
            return null;
        }
        if (getChildWidgetContainer().getParent() == null) {
            ek8.d(viewGroup, getChildWidgetContainer(), Integer.valueOf(viewGroup.getChildCount()));
        }
        return getChildWidgetContainer();
    }

    public final /* synthetic */ <T> jr args(String key, T defaultValue) {
        hhd.M();
        throw null;
    }

    public final <T> nl0 binding(s16 bindAction) {
        return new nl0(this, new ljc(15, bindAction), new drf(this, 1), 8);
    }

    public final n0c childRouter(int containerId, u16 routerBuilder) {
        return new nl0(this, new odc(this, containerId, routerBuilder), (drf) null, 12);
    }

    public final n0c childSlotRouter(int containerId) {
        return new nl0(this, new crf(this, containerId, 0), (drf) null, 12);
    }

    public final <T> void collectInViewScope(pj5 pj5Var, ob7 ob7Var, i26 i26Var) {
        ez3.N(new ck5(wx3.e(pj5Var, getViewLifecycleOwner().R(), ob7Var), new grf(i26Var, null), 5), getViewLifecycleScope());
    }

    public final <VM extends taf> t97 createViewModelLazy(Class<VM> viewModelClass, s16 factoryProducer) {
        mrf mrfVar = this.viewModelStore;
        saf safVar = (saf) factoryProducer.invoke();
        mrfVar.getClass();
        mrfVar.b.k(rf0.h("one.me.sdk.arch.ViewModelStore:key:", viewModelClass.getCanonicalName()), safVar);
        return new hrf(this, viewModelClass);
    }

    public final void doActionIfRootExist(u16 action) {
        View view = getView();
        if (view != null) {
            action.invoke(view);
        }
    }

    public final <V extends View> V findViewById(int id) {
        View view = getView();
        if (view != null) {
            return (V) view.findViewById(id);
        }
        return null;
    }

    /* renamed from: getCleanActions$arch_release, reason: from getter */
    public final jc9 getCleanActions() {
        return this.cleanActions;
    }

    public final Context getContext() {
        return requireActivity();
    }

    /* renamed from: getInsetsConfig, reason: from getter */
    public sy6 getC() {
        return this.insetsConfig;
    }

    public final yb7 getLifecycleScope() {
        return xs7.A(this.lifecycleOwner);
    }

    /* renamed from: getScopeId-IluPPks, reason: from getter */
    public String getB() {
        return this.scopeId;
    }

    /* renamed from: getScreenDelegate, reason: from getter */
    public rnc getJ0() {
        return this.screenDelegate;
    }

    /* renamed from: getSharedViewModel-cp94BC8, reason: not valid java name */
    public final <VM extends taf> t97 m40getSharedViewModelcp94BC8(String scopeId, Class<VM> viewModelClass, s16 defaultFactory) {
        return new xaf(this, scopeId, viewModelClass, defaultFactory);
    }

    public final nc7 getViewLifecycleOwner() {
        return this._viewLifecycleOwner;
    }

    public final yb7 getViewLifecycleScope() {
        return xs7.A(this._viewLifecycleOwner);
    }

    /* renamed from: getViewModelStore$arch_release, reason: from getter */
    public final mrf getViewModelStore() {
        return this.viewModelStore;
    }

    /* renamed from: isDialog, reason: from getter */
    public boolean getA0() {
        return this.isDialog;
    }

    @Override // defpackage.rr3
    public void onActivityPaused(Activity activity) {
    }

    @Override // defpackage.rr3
    public void onActivityResumed(Activity activity) {
    }

    @Override // defpackage.rr3
    public void onChangeStarted(wr3 changeHandler, xr3 changeType) {
        if (changeType == xr3.POP_ENTER || changeType == xr3.PUSH_ENTER) {
            getJ0().l();
        }
    }

    @Override // defpackage.rr3
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedViewState) {
        return inflater.inflate(this.layoutRes, container, false);
    }

    public void onUpdateArgs(Bundle oldArgs, Bundle newArgs) {
    }

    public void onViewCreated(View view) {
    }

    public final im requireActivity() {
        return (im) getActivity();
    }

    public final Resources requireResources() {
        Resources resources = getResources();
        if (resources != null) {
            return resources;
        }
        throw new IllegalArgumentException(("Resources are null because of widget " + this + " is not attached to an activity").toString());
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalArgumentException("view is null!".toString());
    }

    /* renamed from: sharedViewModel-qk3jasM, reason: not valid java name */
    public final /* synthetic */ <VM extends taf> t97 m41sharedViewModelqk3jasM(String scopeId, s16 defaultFactory) {
        hhd.M();
        throw null;
    }

    public final void updateArgs(Bundle newArgs) {
        Bundle bundleDeepCopy = getArgs().deepCopy();
        getArgs().clear();
        getArgs().putAll(newArgs);
        onUpdateArgs(bundleDeepCopy, getArgs());
    }

    public final <T extends View> n0c viewBinding(int id) {
        return new nl0(this, new crf(this, id, 1), new drf(this, 0), new erf(this, 0));
    }

    public final /* synthetic */ <VM extends taf> t97 viewModel(s16 vmProducer) {
        hhd.M();
        throw null;
    }

    public /* synthetic */ Widget(Bundle bundle, int i, int i2, x54 x54Var) {
        this((i2 & 1) != 0 ? null : bundle, (i2 & 2) != 0 ? -1 : i);
    }

    public final /* synthetic */ <T> jr args(String key) {
        hhd.M();
        throw null;
    }

    public Widget(Bundle bundle, int i) {
        super(bundle);
        this.layoutRes = i;
        this.viewModelStore = new mrf();
        this.cleanActions = new jc9(3);
        this.scopeId = "default";
        this.insetsConfig = sy6.c;
        this.screenDelegate = j06.Y;
        this.tag = getClass().getName();
        irf irfVar = new irf(this);
        this.internalLifecycleListener = irfVar;
        ds3 ds3Var = new ds3();
        ds3Var.a = new pc7(ds3Var);
        addLifecycleListener(new o63(2, ds3Var));
        this._viewLifecycleOwner = ds3Var;
        udd.q(getClass().getName(), "allocations count = " + allocationsCount.incrementAndGet());
        addLifecycleListener(irfVar);
        addLifecycleListener(un7.a);
        this.childWidgetContainer = ez3.O(3, new q6e(13, this));
    }
}
