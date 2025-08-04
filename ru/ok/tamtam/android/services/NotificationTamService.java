package ru.ok.tamtam.android.services;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.h1d;
import defpackage.hw4;
import defpackage.j1d;
import defpackage.nqc;
import defpackage.pfa;
import defpackage.r7e;
import defpackage.s16;
import defpackage.udd;
import kotlin.Metadata;
import ru.ok.tamtam.android.services.NotificationTamService;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lru/ok/tamtam/android/services/NotificationTamService;", "Landroid/app/Service;", "<init>", "()V", "tamtam-android-sdk_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class NotificationTamService extends Service {
    public static final /* synthetic */ int y0 = 0;
    public final r7e X;
    public final r7e Y;
    public final r7e Z;
    public nqc a;
    public final r7e b;
    public final r7e c;
    public final r7e o;
    public final r7e w0;
    public final r7e x0;

    public NotificationTamService() {
        final int i = 0;
        this.b = new r7e(new s16(this) { // from class: op9
            public final /* synthetic */ NotificationTamService b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        nqc nqcVar = this.b.a;
                        if (nqcVar == null) {
                            nqcVar = null;
                        }
                        return nqcVar.q();
                    case 1:
                        NotificationTamService notificationTamService = this.b;
                        nqc nqcVar2 = notificationTamService.a;
                        if (nqcVar2 == null) {
                            nqcVar2 = null;
                        }
                        ju3 ju3VarB = ((n3a) nqcVar2.s()).b();
                        nqc nqcVar3 = notificationTamService.a;
                        return n1g.a(ju3VarB.plus(new qj((nqcVar3 != null ? nqcVar3 : null).i())).plus(x87.c()));
                    case 2:
                        nqc nqcVar4 = this.b.a;
                        if (nqcVar4 == null) {
                            nqcVar4 = null;
                        }
                        return (p7a) nqcVar4.l().f.getValue();
                    case 3:
                        nqc nqcVar5 = this.b.a;
                        if (nqcVar5 == null) {
                            nqcVar5 = null;
                        }
                        return nqcVar5.f();
                    case 4:
                        nqc nqcVar6 = this.b.a;
                        if (nqcVar6 == null) {
                            nqcVar6 = null;
                        }
                        return ((hz3) ((a04) nqcVar6.getAccessor().c(a04.class))).b;
                    case 5:
                        nqc nqcVar7 = this.b.a;
                        if (nqcVar7 == null) {
                            nqcVar7 = null;
                        }
                        return (m0c) nqcVar7.getAccessor().c(m0c.class);
                    case 6:
                        nqc nqcVar8 = this.b.a;
                        if (nqcVar8 == null) {
                            nqcVar8 = null;
                        }
                        return (mr9) nqcVar8.l().h.getValue();
                    default:
                        nqc nqcVar9 = this.b.a;
                        if (nqcVar9 == null) {
                            nqcVar9 = null;
                        }
                        return (kq9) nqcVar9.l().g.getValue();
                }
            }
        });
        final int i2 = 1;
        this.c = new r7e(new s16(this) { // from class: op9
            public final /* synthetic */ NotificationTamService b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        nqc nqcVar = this.b.a;
                        if (nqcVar == null) {
                            nqcVar = null;
                        }
                        return nqcVar.q();
                    case 1:
                        NotificationTamService notificationTamService = this.b;
                        nqc nqcVar2 = notificationTamService.a;
                        if (nqcVar2 == null) {
                            nqcVar2 = null;
                        }
                        ju3 ju3VarB = ((n3a) nqcVar2.s()).b();
                        nqc nqcVar3 = notificationTamService.a;
                        return n1g.a(ju3VarB.plus(new qj((nqcVar3 != null ? nqcVar3 : null).i())).plus(x87.c()));
                    case 2:
                        nqc nqcVar4 = this.b.a;
                        if (nqcVar4 == null) {
                            nqcVar4 = null;
                        }
                        return (p7a) nqcVar4.l().f.getValue();
                    case 3:
                        nqc nqcVar5 = this.b.a;
                        if (nqcVar5 == null) {
                            nqcVar5 = null;
                        }
                        return nqcVar5.f();
                    case 4:
                        nqc nqcVar6 = this.b.a;
                        if (nqcVar6 == null) {
                            nqcVar6 = null;
                        }
                        return ((hz3) ((a04) nqcVar6.getAccessor().c(a04.class))).b;
                    case 5:
                        nqc nqcVar7 = this.b.a;
                        if (nqcVar7 == null) {
                            nqcVar7 = null;
                        }
                        return (m0c) nqcVar7.getAccessor().c(m0c.class);
                    case 6:
                        nqc nqcVar8 = this.b.a;
                        if (nqcVar8 == null) {
                            nqcVar8 = null;
                        }
                        return (mr9) nqcVar8.l().h.getValue();
                    default:
                        nqc nqcVar9 = this.b.a;
                        if (nqcVar9 == null) {
                            nqcVar9 = null;
                        }
                        return (kq9) nqcVar9.l().g.getValue();
                }
            }
        });
        final int i3 = 2;
        this.o = new r7e(new s16(this) { // from class: op9
            public final /* synthetic */ NotificationTamService b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        nqc nqcVar = this.b.a;
                        if (nqcVar == null) {
                            nqcVar = null;
                        }
                        return nqcVar.q();
                    case 1:
                        NotificationTamService notificationTamService = this.b;
                        nqc nqcVar2 = notificationTamService.a;
                        if (nqcVar2 == null) {
                            nqcVar2 = null;
                        }
                        ju3 ju3VarB = ((n3a) nqcVar2.s()).b();
                        nqc nqcVar3 = notificationTamService.a;
                        return n1g.a(ju3VarB.plus(new qj((nqcVar3 != null ? nqcVar3 : null).i())).plus(x87.c()));
                    case 2:
                        nqc nqcVar4 = this.b.a;
                        if (nqcVar4 == null) {
                            nqcVar4 = null;
                        }
                        return (p7a) nqcVar4.l().f.getValue();
                    case 3:
                        nqc nqcVar5 = this.b.a;
                        if (nqcVar5 == null) {
                            nqcVar5 = null;
                        }
                        return nqcVar5.f();
                    case 4:
                        nqc nqcVar6 = this.b.a;
                        if (nqcVar6 == null) {
                            nqcVar6 = null;
                        }
                        return ((hz3) ((a04) nqcVar6.getAccessor().c(a04.class))).b;
                    case 5:
                        nqc nqcVar7 = this.b.a;
                        if (nqcVar7 == null) {
                            nqcVar7 = null;
                        }
                        return (m0c) nqcVar7.getAccessor().c(m0c.class);
                    case 6:
                        nqc nqcVar8 = this.b.a;
                        if (nqcVar8 == null) {
                            nqcVar8 = null;
                        }
                        return (mr9) nqcVar8.l().h.getValue();
                    default:
                        nqc nqcVar9 = this.b.a;
                        if (nqcVar9 == null) {
                            nqcVar9 = null;
                        }
                        return (kq9) nqcVar9.l().g.getValue();
                }
            }
        });
        final int i4 = 3;
        this.X = new r7e(new s16(this) { // from class: op9
            public final /* synthetic */ NotificationTamService b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        nqc nqcVar = this.b.a;
                        if (nqcVar == null) {
                            nqcVar = null;
                        }
                        return nqcVar.q();
                    case 1:
                        NotificationTamService notificationTamService = this.b;
                        nqc nqcVar2 = notificationTamService.a;
                        if (nqcVar2 == null) {
                            nqcVar2 = null;
                        }
                        ju3 ju3VarB = ((n3a) nqcVar2.s()).b();
                        nqc nqcVar3 = notificationTamService.a;
                        return n1g.a(ju3VarB.plus(new qj((nqcVar3 != null ? nqcVar3 : null).i())).plus(x87.c()));
                    case 2:
                        nqc nqcVar4 = this.b.a;
                        if (nqcVar4 == null) {
                            nqcVar4 = null;
                        }
                        return (p7a) nqcVar4.l().f.getValue();
                    case 3:
                        nqc nqcVar5 = this.b.a;
                        if (nqcVar5 == null) {
                            nqcVar5 = null;
                        }
                        return nqcVar5.f();
                    case 4:
                        nqc nqcVar6 = this.b.a;
                        if (nqcVar6 == null) {
                            nqcVar6 = null;
                        }
                        return ((hz3) ((a04) nqcVar6.getAccessor().c(a04.class))).b;
                    case 5:
                        nqc nqcVar7 = this.b.a;
                        if (nqcVar7 == null) {
                            nqcVar7 = null;
                        }
                        return (m0c) nqcVar7.getAccessor().c(m0c.class);
                    case 6:
                        nqc nqcVar8 = this.b.a;
                        if (nqcVar8 == null) {
                            nqcVar8 = null;
                        }
                        return (mr9) nqcVar8.l().h.getValue();
                    default:
                        nqc nqcVar9 = this.b.a;
                        if (nqcVar9 == null) {
                            nqcVar9 = null;
                        }
                        return (kq9) nqcVar9.l().g.getValue();
                }
            }
        });
        final int i5 = 4;
        this.Y = new r7e(new s16(this) { // from class: op9
            public final /* synthetic */ NotificationTamService b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        nqc nqcVar = this.b.a;
                        if (nqcVar == null) {
                            nqcVar = null;
                        }
                        return nqcVar.q();
                    case 1:
                        NotificationTamService notificationTamService = this.b;
                        nqc nqcVar2 = notificationTamService.a;
                        if (nqcVar2 == null) {
                            nqcVar2 = null;
                        }
                        ju3 ju3VarB = ((n3a) nqcVar2.s()).b();
                        nqc nqcVar3 = notificationTamService.a;
                        return n1g.a(ju3VarB.plus(new qj((nqcVar3 != null ? nqcVar3 : null).i())).plus(x87.c()));
                    case 2:
                        nqc nqcVar4 = this.b.a;
                        if (nqcVar4 == null) {
                            nqcVar4 = null;
                        }
                        return (p7a) nqcVar4.l().f.getValue();
                    case 3:
                        nqc nqcVar5 = this.b.a;
                        if (nqcVar5 == null) {
                            nqcVar5 = null;
                        }
                        return nqcVar5.f();
                    case 4:
                        nqc nqcVar6 = this.b.a;
                        if (nqcVar6 == null) {
                            nqcVar6 = null;
                        }
                        return ((hz3) ((a04) nqcVar6.getAccessor().c(a04.class))).b;
                    case 5:
                        nqc nqcVar7 = this.b.a;
                        if (nqcVar7 == null) {
                            nqcVar7 = null;
                        }
                        return (m0c) nqcVar7.getAccessor().c(m0c.class);
                    case 6:
                        nqc nqcVar8 = this.b.a;
                        if (nqcVar8 == null) {
                            nqcVar8 = null;
                        }
                        return (mr9) nqcVar8.l().h.getValue();
                    default:
                        nqc nqcVar9 = this.b.a;
                        if (nqcVar9 == null) {
                            nqcVar9 = null;
                        }
                        return (kq9) nqcVar9.l().g.getValue();
                }
            }
        });
        final int i6 = 5;
        this.Z = new r7e(new s16(this) { // from class: op9
            public final /* synthetic */ NotificationTamService b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        nqc nqcVar = this.b.a;
                        if (nqcVar == null) {
                            nqcVar = null;
                        }
                        return nqcVar.q();
                    case 1:
                        NotificationTamService notificationTamService = this.b;
                        nqc nqcVar2 = notificationTamService.a;
                        if (nqcVar2 == null) {
                            nqcVar2 = null;
                        }
                        ju3 ju3VarB = ((n3a) nqcVar2.s()).b();
                        nqc nqcVar3 = notificationTamService.a;
                        return n1g.a(ju3VarB.plus(new qj((nqcVar3 != null ? nqcVar3 : null).i())).plus(x87.c()));
                    case 2:
                        nqc nqcVar4 = this.b.a;
                        if (nqcVar4 == null) {
                            nqcVar4 = null;
                        }
                        return (p7a) nqcVar4.l().f.getValue();
                    case 3:
                        nqc nqcVar5 = this.b.a;
                        if (nqcVar5 == null) {
                            nqcVar5 = null;
                        }
                        return nqcVar5.f();
                    case 4:
                        nqc nqcVar6 = this.b.a;
                        if (nqcVar6 == null) {
                            nqcVar6 = null;
                        }
                        return ((hz3) ((a04) nqcVar6.getAccessor().c(a04.class))).b;
                    case 5:
                        nqc nqcVar7 = this.b.a;
                        if (nqcVar7 == null) {
                            nqcVar7 = null;
                        }
                        return (m0c) nqcVar7.getAccessor().c(m0c.class);
                    case 6:
                        nqc nqcVar8 = this.b.a;
                        if (nqcVar8 == null) {
                            nqcVar8 = null;
                        }
                        return (mr9) nqcVar8.l().h.getValue();
                    default:
                        nqc nqcVar9 = this.b.a;
                        if (nqcVar9 == null) {
                            nqcVar9 = null;
                        }
                        return (kq9) nqcVar9.l().g.getValue();
                }
            }
        });
        final int i7 = 6;
        this.w0 = new r7e(new s16(this) { // from class: op9
            public final /* synthetic */ NotificationTamService b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        nqc nqcVar = this.b.a;
                        if (nqcVar == null) {
                            nqcVar = null;
                        }
                        return nqcVar.q();
                    case 1:
                        NotificationTamService notificationTamService = this.b;
                        nqc nqcVar2 = notificationTamService.a;
                        if (nqcVar2 == null) {
                            nqcVar2 = null;
                        }
                        ju3 ju3VarB = ((n3a) nqcVar2.s()).b();
                        nqc nqcVar3 = notificationTamService.a;
                        return n1g.a(ju3VarB.plus(new qj((nqcVar3 != null ? nqcVar3 : null).i())).plus(x87.c()));
                    case 2:
                        nqc nqcVar4 = this.b.a;
                        if (nqcVar4 == null) {
                            nqcVar4 = null;
                        }
                        return (p7a) nqcVar4.l().f.getValue();
                    case 3:
                        nqc nqcVar5 = this.b.a;
                        if (nqcVar5 == null) {
                            nqcVar5 = null;
                        }
                        return nqcVar5.f();
                    case 4:
                        nqc nqcVar6 = this.b.a;
                        if (nqcVar6 == null) {
                            nqcVar6 = null;
                        }
                        return ((hz3) ((a04) nqcVar6.getAccessor().c(a04.class))).b;
                    case 5:
                        nqc nqcVar7 = this.b.a;
                        if (nqcVar7 == null) {
                            nqcVar7 = null;
                        }
                        return (m0c) nqcVar7.getAccessor().c(m0c.class);
                    case 6:
                        nqc nqcVar8 = this.b.a;
                        if (nqcVar8 == null) {
                            nqcVar8 = null;
                        }
                        return (mr9) nqcVar8.l().h.getValue();
                    default:
                        nqc nqcVar9 = this.b.a;
                        if (nqcVar9 == null) {
                            nqcVar9 = null;
                        }
                        return (kq9) nqcVar9.l().g.getValue();
                }
            }
        });
        final int i8 = 7;
        this.x0 = new r7e(new s16(this) { // from class: op9
            public final /* synthetic */ NotificationTamService b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i8) {
                    case 0:
                        nqc nqcVar = this.b.a;
                        if (nqcVar == null) {
                            nqcVar = null;
                        }
                        return nqcVar.q();
                    case 1:
                        NotificationTamService notificationTamService = this.b;
                        nqc nqcVar2 = notificationTamService.a;
                        if (nqcVar2 == null) {
                            nqcVar2 = null;
                        }
                        ju3 ju3VarB = ((n3a) nqcVar2.s()).b();
                        nqc nqcVar3 = notificationTamService.a;
                        return n1g.a(ju3VarB.plus(new qj((nqcVar3 != null ? nqcVar3 : null).i())).plus(x87.c()));
                    case 2:
                        nqc nqcVar4 = this.b.a;
                        if (nqcVar4 == null) {
                            nqcVar4 = null;
                        }
                        return (p7a) nqcVar4.l().f.getValue();
                    case 3:
                        nqc nqcVar5 = this.b.a;
                        if (nqcVar5 == null) {
                            nqcVar5 = null;
                        }
                        return nqcVar5.f();
                    case 4:
                        nqc nqcVar6 = this.b.a;
                        if (nqcVar6 == null) {
                            nqcVar6 = null;
                        }
                        return ((hz3) ((a04) nqcVar6.getAccessor().c(a04.class))).b;
                    case 5:
                        nqc nqcVar7 = this.b.a;
                        if (nqcVar7 == null) {
                            nqcVar7 = null;
                        }
                        return (m0c) nqcVar7.getAccessor().c(m0c.class);
                    case 6:
                        nqc nqcVar8 = this.b.a;
                        if (nqcVar8 == null) {
                            nqcVar8 = null;
                        }
                        return (mr9) nqcVar8.l().h.getValue();
                    default:
                        nqc nqcVar9 = this.b.a;
                        if (nqcVar9 == null) {
                            nqcVar9 = null;
                        }
                        return (kq9) nqcVar9.l().g.getValue();
                }
            }
        });
    }

    public static final void a(long j, CharSequence charSequence, NotificationTamService notificationTamService, long j2) {
        if (j2 == 0) {
            udd.t("ru.ok.tamtam.android.services.NotificationTamService", "directReply: failed to send message, no chat in cache for chatServerId=%d", Long.valueOf(j));
            return;
        }
        j1d j1dVar = new j1d(new h1d(j2, charSequence.toString(), true, hw4.a));
        nqc nqcVar = notificationTamService.a;
        if (nqcVar == null) {
            nqcVar = null;
        }
        nqcVar.u().a(j1dVar);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.a = pfa.x(getApplicationContext());
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        udd.q("ru.ok.tamtam.android.services.NotificationTamService", "onDestroy");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010e  */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int onStartCommand(android.content.Intent r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 816
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.tamtam.android.services.NotificationTamService.onStartCommand(android.content.Intent, int, int):int");
    }
}
