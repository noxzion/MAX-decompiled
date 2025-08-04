package defpackage;

import java.util.ArrayList;
import java.util.List;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final /* synthetic */ class m2c implements j26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ n2c b;
    public final /* synthetic */ List c;

    public /* synthetic */ m2c(n2c n2cVar, List list, int i) {
        this.a = i;
        this.b = n2cVar;
        this.c = list;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public final Object mo45apply(Object obj) {
        switch (this.a) {
            case 0:
                n2c n2cVar = this.b;
                n2cVar.getClass();
                return new y63(1, new pd9(n2cVar, (b2c) obj, (ArrayList) this.c, 1));
            case 1:
                final OneMeRoomDatabase oneMeRoomDatabase = (OneMeRoomDatabase) obj;
                final n2c n2cVar2 = this.b;
                n2cVar2.getClass();
                final List list = this.c;
                final int i = 0;
                return new y63(1, new j6() { // from class: k2c
                    @Override // defpackage.j6
                    public final void run() {
                        switch (i) {
                            case 0:
                                n2c n2cVar3 = n2cVar2;
                                n2cVar3.getClass();
                                OneMeRoomDatabase oneMeRoomDatabase2 = oneMeRoomDatabase;
                                oneMeRoomDatabase2.q(new px4(n2cVar3, oneMeRoomDatabase2, list, 23));
                                break;
                            default:
                                n2c n2cVar4 = n2cVar2;
                                n2cVar4.getClass();
                                oneMeRoomDatabase.q(new hg9(n2cVar4, 26, (ArrayList) list));
                                break;
                        }
                    }
                });
            default:
                final OneMeRoomDatabase oneMeRoomDatabase2 = (OneMeRoomDatabase) obj;
                final n2c n2cVar3 = this.b;
                n2cVar3.getClass();
                final ArrayList arrayList = (ArrayList) this.c;
                final int i2 = 1;
                return new y63(1, new j6() { // from class: k2c
                    @Override // defpackage.j6
                    public final void run() {
                        switch (i2) {
                            case 0:
                                n2c n2cVar32 = n2cVar3;
                                n2cVar32.getClass();
                                OneMeRoomDatabase oneMeRoomDatabase22 = oneMeRoomDatabase2;
                                oneMeRoomDatabase22.q(new px4(n2cVar32, oneMeRoomDatabase22, arrayList, 23));
                                break;
                            default:
                                n2c n2cVar4 = n2cVar3;
                                n2cVar4.getClass();
                                oneMeRoomDatabase2.q(new hg9(n2cVar4, 26, (ArrayList) arrayList));
                                break;
                        }
                    }
                });
        }
    }
}
