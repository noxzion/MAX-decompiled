package defpackage;

import android.content.Context;
import android.content.Intent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import one.me.rlottie.RLottieImageView;
import one.me.sdk.concurrent.watchdog.ThreadExecutorStuckException;
import ru.ok.messages.contacts.profile.ActContactAvatars;
import ru.ok.messages.views.ActProfilePhoto;

/* loaded from: classes2.dex */
public final /* synthetic */ class je2 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;

    public /* synthetic */ je2(long j, int i) {
        this.a = i;
        this.b = j;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) throws IOException {
        StackTraceElement[] stackTrace;
        jue jueVar = jue.a;
        long j = this.b;
        switch (this.a) {
            case 0:
                y52 y52Var = (y52) obj;
                b62 b62Var = y52Var.r;
                if (b62Var == null) {
                    b62Var = b62.g;
                }
                a62 a62VarA = b62Var.a();
                a62VarA.c = j;
                y52Var.r = a62VarA.a();
                return jueVar;
            case 1:
                return Long.valueOf(j);
            case 2:
                return Boolean.valueOf(((i22) obj).b.a == j);
            case 3:
                Context context = (Context) obj;
                int i = ActProfilePhoto.c1;
                i22 i22Var = (i22) ((aw2) ((bv2) ((o2a) ((k93) vl.o.c.getValue())).getAccessor().c(bv2.class))).m(j).a.getValue();
                if (i22Var != null) {
                    fj0 fj0Var = fj0.c;
                    ej0 ej0Var = ej0.a;
                    o62 o62Var = i22Var.b;
                    o62Var.b(fj0Var, ej0Var);
                    String str = o62Var.i;
                    boolean zP = r1g.p(str);
                    ej0 ej0Var2 = ej0.b;
                    fj0 fj0Var2 = fj0.X;
                    if (!zP) {
                        vx3.t(str, fj0Var2, ej0Var2);
                    }
                    fj0 fj0Var3 = fj0.a;
                    lg7 lg7VarC = hwf.c();
                    Iterator it = new nv7(ij0.a).iterator();
                    while (true) {
                        ListIterator listIterator = ((zcc) it).b;
                        if (listIterator.hasPrevious()) {
                            fj0 fj0Var4 = (fj0) listIterator.previous();
                            if (fj0Var4.compareTo(fj0Var3) >= 0 && fj0Var4.compareTo(fj0Var2) <= 0) {
                                String strF = i22Var.f(fj0Var4, ej0Var2);
                                if (strF != null) {
                                    lg7VarC.add(strF);
                                }
                                String strF2 = i22Var.f(fj0Var4, ej0Var);
                                if (strF2 != null) {
                                    lg7VarC.add(strF2);
                                }
                            }
                        } else {
                            i6 i6Var = new i6(hwf.a(lg7VarC), i22Var.p());
                            Intent intent = new Intent(context, (Class<?>) ActProfilePhoto.class);
                            intent.putExtra("ru.ok.tamtam.extra.PHOTO_HOLDER", i6Var);
                            context.startActivity(intent);
                        }
                    }
                }
                return jueVar;
            case 4:
                Context context2 = (Context) obj;
                int i2 = ActContactAvatars.l1;
                Intent intent2 = new Intent(context2, (Class<?>) ActContactAvatars.class);
                intent2.putExtra("ru.ok.tamtam.extra.CONTACT_ID", j);
                context2.startActivity(intent2);
                return jueVar;
            case 5:
                return Boolean.valueOf(hhd.f(hhd.E((RLottieImageView) obj, xqb.tag_reaction_effects_view), Long.valueOf(j)));
            case 6:
                return Boolean.valueOf(((zta) obj).a == j);
            default:
                pef pefVar = (pef) obj;
                int i3 = ThreadExecutorStuckException.a;
                StringBuilder sb = new StringBuilder("WatchdogTask(\n\tsubmitThread='");
                sb.append(pefVar.a);
                sb.append("',\n\trunningThread='");
                String strC0 = null;
                Thread thread = pefVar.d;
                String name = thread != null ? thread.getName() : null;
                if (name == null) {
                    name = "";
                }
                sb.append(name);
                long jB = pefVar.b(j);
                int i4 = zp4.o;
                if (zp4.c(jB, mt0.P(0, eq4.NANOSECONDS)) > 0) {
                    sb.append("',\n\texecutionTime=");
                    sb.append(zp4.e(jB));
                }
                long j2 = pefVar.c;
                long j3 = pefVar.b;
                if (!zp4.d(j2, j3)) {
                    j = j2;
                }
                long jE = zp4.e(zp4.g(j, j3));
                if (jE > 0) {
                    sb.append(",\n\tqueueTime=");
                    sb.append(jE);
                }
                if (thread != Thread.currentThread()) {
                    sb.append(",\n\tstate=" + (thread != null ? thread.getState() : null));
                    sb.append(",\n\tlocked_stacktrace=\n");
                    if (thread != null && (stackTrace = thread.getStackTrace()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (StackTraceElement stackTraceElement : stackTrace) {
                            if (!p0e.Q(stackTraceElement.getClassName(), "java.util.concurrent", false) && !p0e.Q(stackTraceElement.getClassName(), "kotlinx.coroutines", false)) {
                                arrayList.add(stackTraceElement);
                            }
                        }
                        strC0 = o23.c0(o23.n0(arrayList, 3), "\n\t\t\t", "\t\t", null, null, 60);
                    }
                    sb.append(strC0);
                }
                List list = pefVar.e;
                if (!list.isEmpty()) {
                    sb.append("\n\tsubmit_stacktrace=\n\t");
                    sb.append(o23.c0(o23.n0(list, 5), "\n\t\t", null, null, null, 62));
                }
                sb.append("\n)");
                return sb.toString();
        }
    }
}
