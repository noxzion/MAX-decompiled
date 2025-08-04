package defpackage;

import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class zud {
    public final aec a;
    public final sh b;
    public final tdc c;

    public zud(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = oneMeRoomDatabase;
        this.b = new sh(oneMeRoomDatabase, 24);
        this.c = new tdc(oneMeRoomDatabase, 9);
    }
}
