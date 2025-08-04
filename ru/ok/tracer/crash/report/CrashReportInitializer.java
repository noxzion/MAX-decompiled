package ru.ok.tracer.crash.report;

import android.content.Context;
import defpackage.doe;
import defpackage.g02;
import defpackage.gwf;
import defpackage.i3d;
import defpackage.ik;
import defpackage.j3d;
import defpackage.koe;
import defpackage.kv2;
import defpackage.loe;
import defpackage.mv4;
import defpackage.nne;
import defpackage.oa2;
import defpackage.ov3;
import defpackage.sne;
import defpackage.sw6;
import defpackage.u9e;
import defpackage.x87;
import defpackage.yn7;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import ru.ok.tracer.TracerInitializer;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lru/ok/tracer/crash/report/CrashReportInitializer;", "Lsw6;", "Lsne;", "<init>", "()V", "tracer-crash-report_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes2.dex */
public final class CrashReportInitializer implements sw6 {
    @Override // defpackage.sw6
    public final List a() {
        return Collections.singletonList(TracerInitializer.class);
    }

    @Override // defpackage.sw6
    public final Object b(final Context context) {
        nne nneVar = nne.a;
        Object obj = nne.c().get(gwf.a);
        ov3 ov3Var = obj instanceof ov3 ? (ov3) obj : null;
        final ov3 ov3Var2 = ov3Var == null ? new ov3(new g02(9)) : ov3Var;
        if (ov3Var2.a) {
            doe.b(context);
        }
        i3d i3dVar = nne.e;
        final i3d i3dVar2 = i3dVar != null ? i3dVar : null;
        u9e u9eVar = nne.f;
        final u9e u9eVar2 = u9eVar != null ? u9eVar : null;
        final mv4 mv4Var = new mv4(1, context);
        final yn7 yn7Var = new yn7(context);
        final oa2 oa2Var = new oa2();
        final j3d j3dVar = new j3d();
        final ik ikVar = new ik(context, ov3Var2.c);
        kv2 kv2Var = new kv2();
        kv2Var.a = mv4Var;
        kv2Var.b = i3dVar2;
        kv2Var.c = u9eVar2;
        kv2Var.o = yn7Var;
        kv2Var.X = j3dVar;
        kv2Var.Y = oa2Var;
        kv2Var.Z = new AtomicInteger();
        sne.b = kv2Var;
        koe.b(new Runnable() { // from class: rne
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:115:0x0238  */
            /* JADX WARN: Removed duplicated region for block: B:172:0x0375  */
            /* JADX WARN: Removed duplicated region for block: B:183:0x03ac  */
            /* JADX WARN: Removed duplicated region for block: B:286:0x0271 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:56:0x00ee  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x0115 A[Catch: all -> 0x0178, TryCatch #6 {all -> 0x0178, blocks: (B:66:0x010d, B:68:0x0115, B:71:0x0131), top: B:261:0x010d }] */
            /* JADX WARN: Removed duplicated region for block: B:95:0x01ac  */
            /* JADX WARN: Removed duplicated region for block: B:96:0x01b1  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() throws java.io.IOException {
                /*
                    Method dump skipped, instructions count: 1261
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.rne.run():void");
            }
        });
        x87.z0(new loe());
        return sne.a;
    }
}
