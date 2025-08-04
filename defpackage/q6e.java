package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.ViewConfiguration;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;
import one.me.chatmedia.viewer.video.VideoViewerWidget;
import one.me.devmenu.threadsviewer.ThreadsStateViewerScreen;
import one.me.login.welcome.WelcomeScreen;
import one.me.sdk.arch.Widget;
import one.me.sdk.conductor.changehandlers.swipe.SwipeWidget;
import one.me.sdk.uikit.qr.QrCodeGenerator;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class q6e implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q6e(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.s16
    public final Object invoke() {
        kcc kccVar;
        final byte b = 0;
        final int i = 1;
        switch (this.a) {
            case 0:
                yie yieVar = (yie) this.b;
                try {
                    kccVar = QrCodeGenerator.nativeRenderSvg(yieVar.a, yieVar.b, yieVar.c);
                } catch (Throwable th) {
                    kccVar = new kcc(th);
                }
                boolean z = kccVar instanceof kcc;
                kcc kccVar2 = kccVar;
                if (z) {
                    kccVar2 = null;
                }
                int[] iArr = (int[]) kccVar2;
                if (iArr == null) {
                    return null;
                }
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                int i2 = yieVar.b;
                int i3 = yieVar.c;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, config);
                bitmapCreateBitmap.setPixels(iArr, 0, i2, 0, 0, i2, i3);
                Paint paint = yieVar.g;
                Shader.TileMode tileMode = yieVar.i;
                paint.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
                yieVar.j = true;
                return jue.a;
            case 1:
                ViewConfiguration viewConfiguration = ViewConfiguration.get(((y6e) this.b).b.getContext());
                int iMax = Math.max(viewConfiguration.getScaledTouchSlop(), viewConfiguration.getScaledPagingTouchSlop()) * 2;
                Integer numValueOf = iMax > 0 ? Integer.valueOf(iMax) : null;
                return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : a24.X(40 * dh4.c().getDisplayMetrics().density));
            case 2:
                int i4 = SwipeWidget.c;
                return Boolean.valueOf(((SwipeWidget) this.b).R());
            case 3:
                return ((x4a) ((ybe) this.b).y0.getValue()).g();
            case 4:
                return new b0f(((rhe) this.b).a);
            case 5:
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                for (pda pdaVar : (Set) ((ul7) this.b).a) {
                    concurrentHashMap.put(pdaVar.getName(), pdaVar);
                }
                String str = x04.e0.e;
                rda rdaVar = rda.a;
                concurrentHashMap.put(str, rdaVar);
                concurrentHashMap.put(db4.e0.e, rdaVar);
                String str2 = pb6.e0.e;
                qda qdaVar = qda.a;
                concurrentHashMap.put(str2, qdaVar);
                concurrentHashMap.put(wf8.e0.e, rdaVar);
                concurrentHashMap.put(ck9.e0.e, qdaVar);
                return concurrentHashMap;
            case 6:
                k77[] k77VarArr = ThreadsStateViewerScreen.X;
                final ThreadsStateViewerScreen threadsStateViewerScreen = (ThreadsStateViewerScreen) this.b;
                nea neaVar = new nea(threadsStateViewerScreen.getContext(), 6);
                neaVar.setId(bpb.threads_state_toolbar);
                neaVar.setTitle("Состояние потоков");
                neaVar.setForm(fea.a);
                neaVar.setLeftActions(new vda(new u16() { // from class: oie
                    @Override // defpackage.u16
                    public final Object invoke(Object obj) {
                        jue jueVar = jue.a;
                        ThreadsStateViewerScreen threadsStateViewerScreen2 = threadsStateViewerScreen;
                        switch (b) {
                            case 0:
                                k77[] k77VarArr2 = ThreadsStateViewerScreen.X;
                                ex9 onBackPressedDispatcher = threadsStateViewerScreen2.getOnBackPressedDispatcher();
                                if (onBackPressedDispatcher != null) {
                                    onBackPressedDispatcher.d();
                                    break;
                                }
                                break;
                            default:
                                k77[] k77VarArr3 = ThreadsStateViewerScreen.X;
                                mie mieVar = (mie) threadsStateViewerScreen2.c.getValue();
                                mieVar.getClass();
                                qod qodVarN = taf.n(mieVar, null, ru3.b, new lie(mieVar, null), 1);
                                mieVar.c.o1(mieVar, mie.X[0], qodVarN);
                                break;
                        }
                        return jueVar;
                    }
                }));
                neaVar.setRightActions(new aea(null, new hea(phc.N1, j9a.G, new u16() { // from class: oie
                    @Override // defpackage.u16
                    public final Object invoke(Object obj) {
                        jue jueVar = jue.a;
                        ThreadsStateViewerScreen threadsStateViewerScreen2 = threadsStateViewerScreen;
                        switch (i) {
                            case 0:
                                k77[] k77VarArr2 = ThreadsStateViewerScreen.X;
                                ex9 onBackPressedDispatcher = threadsStateViewerScreen2.getOnBackPressedDispatcher();
                                if (onBackPressedDispatcher != null) {
                                    onBackPressedDispatcher.d();
                                    break;
                                }
                                break;
                            default:
                                k77[] k77VarArr3 = ThreadsStateViewerScreen.X;
                                mie mieVar = (mie) threadsStateViewerScreen2.c.getValue();
                                mieVar.getClass();
                                qod qodVarN = taf.n(mieVar, null, ru3.b, new lie(mieVar, null), 1);
                                mieVar.c.o1(mieVar, mie.X[0], qodVarN);
                                break;
                        }
                        return jueVar;
                    }
                }, 6)));
                return neaVar;
            case 7:
                float fIntValue = ((Number) ((r7e) ((b0d) this.b).o).getValue()).intValue();
                return Integer.valueOf((int) (fIntValue - (0.4f * fIntValue)));
            case 8:
                h6f h6fVar = (h6f) this.b;
                h6fVar.z0 = true;
                h6fVar.f();
                return jue.a;
            case 9:
                return new i7f((f7f) this.b);
            case 10:
                k77[] k77VarArr2 = VideoViewerWidget.y0;
                i9f i9fVarN0 = ((VideoViewerWidget) this.b).n0();
                if (i9fVarN0 != null) {
                    return ((ChatMediaViewerScreen) i9fVarN0).z0();
                }
                return null;
            case 11:
                return ((kmf) this.b).s().k;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                k77[] k77VarArr3 = WelcomeScreen.w0;
                return new sz6(((WelcomeScreen) this.b).getRouter());
            case 13:
                return Widget.childWidgetContainer_delegate$lambda$13((Widget) this.b);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new jrf(((jrf) this.b).b, 1);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                di9 di9Var = new di9();
                gtf gtfVar = (gtf) this.b;
                di9Var.c = gtfVar.a;
                di9Var.a = Math.min(100, 50);
                t97 t97Var = gtfVar.c;
                di9Var.d = ((x4a) t97Var.getValue()).b();
                di9Var.b = ((x4a) t97Var.getValue()).a();
                return new sa3(di9Var);
            default:
                udd.q("mtf", "start init property workManager");
                mtf mtfVar = (mtf) this.b;
                itf itfVarD = itf.d(new ltf(mtfVar, mtfVar.a));
                udd.q("mtf", "workManager property inited!");
                do7 do7Var = new do7(i, b);
                synchronized (a24.c) {
                    a24.d = do7Var;
                }
                return itfVarD;
        }
    }
}
