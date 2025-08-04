package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import one.me.android.OneMeApplication;
import one.me.messages.list.loader.MessageModel;
import one.me.sdk.conductor.changehandlers.swipe.SwipeWidget;
import one.me.sdk.messagewrite.mention.SuggestionsWidget;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.onechat.reactions.ReactionsViewModel;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class k61 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ k61(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.o = obj3;
    }

    @Override // defpackage.s16
    public final Object invoke() throws Throwable {
        String[] strArr;
        boolean zB;
        int i = 2;
        int i2 = 0;
        Field field = null;
        ValueAnimator valueAnimator = null;
        switch (this.a) {
            case 0:
                List list = (List) this.c;
                p61 p61Var = (p61) this.b;
                p61Var.B0 = list;
                ug4 ug4Var = (ug4) this.o;
                ug4Var.getClass();
                ug4Var.a(new c9(i2, p61Var));
                return jue.a;
            case 1:
                yl1 yl1Var = (yl1) this.b;
                le1 le1Var = (le1) this.c;
                String str = (String) this.o;
                py0 py0Var = (py0) ((vx0) yl1Var.d.getValue());
                fn6 fn6Var = udd.e;
                if (fn6Var != null) {
                    py0Var.getClass();
                    if (fn6Var.c()) {
                        fn6Var.d(tn7.X, "CallAdminSettingsController", "Removing user " + le1Var + " from call", null);
                    }
                }
                Conversation conversationA = py0Var.d().a();
                if (conversationA != null) {
                    conversationA.removeParticipant(xja.d(le1Var), false);
                }
                hcd hcdVar = yl1Var.i;
                uh1 uh1Var = wh1.b;
                hcdVar.g(new uh1(new jge(r1a.I0, cs.g0(new Object[]{str})), Integer.valueOf(n1a.y0)));
                return jue.a;
            case 2:
                fb6 fb6Var = (fb6) this.b;
                if (!fb6Var.a()) {
                    return null;
                }
                String str2 = fb6Var.b;
                udd.q(str2, "Start creating FirebaseApp");
                long jNanoTime = System.nanoTime();
                t97 t97Var = (t97) this.c;
                vqc vqcVar = (vqc) ((xzc) t97Var.getValue());
                vqcVar.getClass();
                if (vqcVar.m(PmsKey.f38fbexecreplace, true)) {
                    vqc vqcVar2 = (vqc) ((xzc) t97Var.getValue());
                    vqcVar2.getClass();
                    Set stringSet = vqcVar2.g.getStringSet(PmsKey.f37fbexecmodifiersnames.name(), null);
                    if (stringSet == null || (strArr = (String[]) stringSet.toArray(new String[0])) == null) {
                        strArr = xzc.b;
                    }
                    udd.q("ReplaceExecutorRegistrarLogic", "start");
                    int length = strArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            try {
                                Field declaredField = Field.class.getDeclaredField(strArr[i3]);
                                declaredField.setAccessible(true);
                                field = declaredField;
                            } catch (Throwable unused) {
                                i3++;
                            }
                        }
                    }
                    if (field != null) {
                        Field fieldO = mt0.o(field, "BG_EXECUTOR");
                        t97 t97Var2 = (t97) this.o;
                        if (fieldO != null) {
                            mt0.I(fieldO, new xq(27, t97Var2));
                            udd.q("ReplaceExecutorRegistrarLogic", "BG_EXECUTOR replaced");
                        }
                        Field fieldO2 = mt0.o(field, "LITE_EXECUTOR");
                        if (fieldO2 != null) {
                            mt0.I(fieldO2, new xq(28, t97Var2));
                            udd.q("ReplaceExecutorRegistrarLogic", "LITE_EXECUTOR replaced");
                        }
                        Field fieldO3 = mt0.o(field, "BLOCKING_EXECUTOR");
                        if (fieldO3 != null) {
                            mt0.I(fieldO3, new xq(29, t97Var2));
                            udd.q("ReplaceExecutorRegistrarLogic", "BLOCKING_EXECUTOR replaced");
                        }
                        Field fieldO4 = mt0.o(field, "SCHEDULER");
                        if (fieldO4 != null) {
                            mt0.I(fieldO4, new r9c(0, t97Var2));
                            udd.q("ReplaceExecutorRegistrarLogic", "SCHEDULER replaced");
                        }
                        udd.q("ReplaceExecutorRegistrarLogic", "finish");
                    }
                }
                ih5 ih5VarE = ih5.e(fb6Var.a);
                int i4 = zp4.o;
                udd.q(str2, "End creating FirebaseApp. Takes ".concat(zp4.j(mt0.Q(System.nanoTime() - jNanoTime, eq4.NANOSECONDS))));
                return ih5VarE;
            case 3:
                OneMeApplication oneMeApplication = (OneMeApplication) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                AtomicReference atomicReference = (AtomicReference) this.o;
                int i5 = OneMeApplication.w0;
                my9 my9Var = new my9(7);
                nqc nqcVar = nqc.a;
                boolean zD = nqcVar.d().d();
                if (zD && !atomicBoolean.get()) {
                    long jNanoTime2 = System.nanoTime();
                    p54 p54Var = (p54) zf0.a.getAccessor().c(p54.class);
                    ft3 ft3Var = new ft3(atomicReference, i);
                    p54Var.getClass();
                    fw2 fw2Var = new fw2("all.chat.folder", ft3Var);
                    nqcVar.g().b();
                    fg0 fg0Var = (fg0) o2a.a.getAccessor().c(fg0.class);
                    fg0Var.getClass();
                    long jNanoTime3 = System.nanoTime();
                    fg0Var.e = !((qna) fg0Var.a.getValue()).b(qna.f);
                    qna qnaVar = (qna) fg0Var.a.getValue();
                    if (Build.VERSION.SDK_INT >= 33) {
                        zB = qnaVar.b(qna.k);
                    } else {
                        qnaVar.getClass();
                        zB = true;
                    }
                    boolean z = true ^ zB;
                    fg0Var.g = z;
                    if (fg0Var.e || z) {
                        xs7.M(bw4.a, new ag0(fg0Var, fw2Var, null));
                    }
                    fn6 fn6Var2 = udd.e;
                    if (fn6Var2 != null && fn6Var2.c()) {
                        tn7 tn7Var = tn7.X;
                        int i6 = zp4.o;
                        fn6Var2.d(tn7Var, "BannersInitialDataStorage", "load time ".concat(zp4.j(mt0.Q(System.nanoTime() - jNanoTime3, eq4.NANOSECONDS))), null);
                    }
                    fn6 fn6Var3 = udd.e;
                    if (fn6Var3 != null && fn6Var3.c()) {
                        tn7 tn7Var2 = tn7.X;
                        int i7 = zp4.o;
                        fn6Var3.d(tn7Var2, "InitialDataStorage", "bannersInitialDataStorage.load by ".concat(zp4.j(mt0.Q(System.nanoTime() - jNanoTime2, eq4.NANOSECONDS))), null);
                    }
                }
                if (((Boolean) atomicReference.get()).booleanValue() || !zD) {
                    udd.q(oneMeApplication.Y, "LegacyChats: async load");
                    ((n3a) nqcVar.s()).b().mo16dispatch(sk9.a, new tg0(6, my9Var));
                } else {
                    udd.q(oneMeApplication.Y, "LegacyChats: sync load");
                    my9Var.invoke();
                }
                return jue.a;
            case 4:
                kd8 kd8Var = (kd8) this.o;
                return new v1a((t97) this.b, (t97) this.c, kd8Var.o, (lh6) kd8Var.b);
            case 5:
                n1b n1bVar = (n1b) ((l3a) this.b).j.getValue();
                ConcurrentHashMap concurrentHashMap = n1bVar.c;
                vo8 vo8Var = (vo8) this.c;
                Long lValueOf = Long.valueOf(vo8Var.b);
                i22 i22Var = (i22) this.o;
                o1b o1bVar = (o1b) concurrentHashMap.computeIfAbsent(lValueOf, new di(15, new to1(n1bVar, vo8Var, i22Var, 11)));
                o1bVar.h(i22Var);
                return o1bVar;
            case 6:
                ((s16) this.b).invoke();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                if (valueAnimatorOfFloat != null) {
                    valueAnimatorOfFloat.setDuration(200L);
                    valueAnimatorOfFloat.addUpdateListener(new zf((View) this.o, 4));
                    valueAnimator = valueAnimatorOfFloat;
                }
                ((hwa) this.c).getClass();
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                return jue.a;
            case 7:
                lhd lhdVar = new lhd(i2, ((ju3) ((t97) this.c).getValue()).limitedParallelism(1, "chat-subscribe"));
                ReactionsViewModel reactionsViewModel = (ReactionsViewModel) this.b;
                return new fo2(reactionsViewModel.b, lhdVar, (t97) this.o, reactionsViewModel.d, reactionsViewModel.c, new yzb(reactionsViewModel, 3));
            case 8:
                return new cg1((Context) ((t97) this.b).getValue(), (bg1) ((fdc) this.c).a.getValue(), (xzc) ((t97) this.o).getValue());
            case 9:
                ((c23) this.b).Y0.invoke(new tv8((qhd) this.c, ((MessageModel) this.o).a, null));
                return jue.a;
            case 10:
                ((c23) this.b).Y0.invoke(new tv8((qhd) this.c, ((MessageModel) this.o).a, null));
                return jue.a;
            case 11:
                ((SuggestionsWidget) ((u2e) this.b)).A0().O0.setValue(new r2e(((kh3) this.c).getAnchorButton(), (x2e) this.o));
                return jue.a;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return ((xh0) ((u98) ((h6e) this.b).a.g.getValue())).a(((wve) this.c).a.a, ((eq3) this.o).c);
            case 13:
                rr3 rr3Var = (rr3) this.b;
                SwipeWidget swipeWidget = (SwipeWidget) this.c;
                ViewGroup viewGroup = (ViewGroup) this.o;
                int i8 = SwipeWidget.c;
                View view = rr3Var.getView();
                if (view == null) {
                    String str3 = swipeWidget.a;
                    fn6 fn6Var4 = udd.e;
                    if (fn6Var4 != null && fn6Var4.c()) {
                        fn6Var4.d(tn7.X, str3, "getUnderlyingViewProvider: underlying view is null, inflating new one", null);
                    }
                    Method method = (Method) zr3.b.T0(null, zr3.a[0]);
                    if (method == null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    view = (View) method.invoke(rr3Var, viewGroup);
                }
                if (view.getParent() == null) {
                    String str4 = swipeWidget.a;
                    fn6 fn6Var5 = udd.e;
                    if (fn6Var5 != null && fn6Var5.c()) {
                        fn6Var5.d(tn7.X, str4, "getUnderlyingViewProvider: underlying view is not attached, adding it to container", null);
                    }
                    viewGroup.addView(view, viewGroup.indexOfChild(viewGroup.findViewById(ypb.swipe_fade)));
                }
                return view;
            default:
                y4e y4eVar = (y4e) this.b;
                h6f h6fVar = (h6f) this.c;
                zq4 zq4Var = (zq4) this.o;
                Size size = y4eVar.b;
                boolean zD2 = y4eVar.e.d();
                String str5 = h6fVar.a;
                fn6 fn6Var6 = udd.e;
                if (fn6Var6 != null && fn6Var6.c()) {
                    fn6Var6.d(tn7.X, str5, "onInputSurface, surface_request_resolution=" + size + ", dr=" + zq4Var + ", isFrontCamera=" + zD2, null);
                }
                s6f s6fVar = h6fVar.y0;
                if (s6fVar == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                w36.d((AtomicBoolean) s6fVar.c, true);
                w36.c((Thread) s6fVar.e);
                SurfaceTexture surfaceTexture = new SurfaceTexture(s6fVar.b);
                surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                Surface surface = new Surface(surfaceTexture);
                h6fVar.A0++;
                y4eVar.c(h6fVar.X, new v2b(h6fVar, 13, zq4Var));
                y4eVar.b(surface, h6fVar.X, new g6f(h6fVar, y4eVar, surfaceTexture, surface));
                surfaceTexture.setOnFrameAvailableListener(new d6f(h6fVar, zD2), h6fVar.o);
                return jue.a;
        }
    }
}
