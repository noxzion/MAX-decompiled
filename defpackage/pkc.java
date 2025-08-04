package defpackage;

import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class pkc {
    public final aec a;
    public final tdc b;
    public final tdc c;
    public final tdc d;

    public pkc(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = oneMeRoomDatabase;
        this.b = new tdc(oneMeRoomDatabase, 4);
        this.c = new tdc(oneMeRoomDatabase, 5);
        this.d = new tdc(oneMeRoomDatabase, 6);
    }

    public final void a(long j, long j2) {
        aec aecVar = this.a;
        aecVar.b();
        tdc tdcVar = this.b;
        yz5 yz5VarF = tdcVar.f();
        yz5VarF.j(1, j);
        yz5VarF.j(2, j2);
        try {
            aecVar.c();
            try {
                yz5VarF.m();
                aecVar.r();
            } finally {
                aecVar.l();
            }
        } finally {
            tdcVar.u(yz5VarF);
        }
    }
}
