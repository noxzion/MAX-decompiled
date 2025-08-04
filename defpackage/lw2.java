package defpackage;

import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import ru.ok.tamtam.nano.ProtoException;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public final class lw2 {
    public final dm4 a;

    public lw2(dm4 dm4Var) {
        this.a = dm4Var;
    }

    public final o62 a(byte[] bArr) throws ProtoException {
        n62 n62Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        Map<Long, Protos.Chat.AdminParticipant> map;
        byte[] bArr2 = b.a;
        try {
            Protos.Chat chat = (Protos.Chat) gr8.mergeFrom(new Protos.Chat(), bArr);
            y52 y52Var = new y52();
            y52Var.a = chat.serverId;
            int i = chat.type;
            if (i != 0) {
                n62Var = n62.b;
                if (i != 1) {
                    if (i == 2) {
                        n62Var = n62.c;
                    } else if (i == 3) {
                        n62Var = n62.o;
                    }
                }
            } else {
                n62Var = n62.a;
            }
            y52Var.b = n62Var;
            int i2 = chat.status;
            m62 m62Var = m62.a;
            switch (i2) {
                case 1:
                    m62Var = m62.b;
                    break;
                case 2:
                    m62Var = m62.c;
                    break;
                case 3:
                    m62Var = m62.o;
                    break;
                case 4:
                    m62Var = m62.X;
                    break;
                case 5:
                    m62Var = m62.Y;
                    break;
                case 6:
                    m62Var = m62.Z;
                    break;
            }
            y52Var.c = m62Var;
            y52Var.d = chat.owner;
            y52Var.e = chat.participants;
            y52Var.f = chat.created;
            y52Var.g = chat.title;
            y52Var.h = chat.baseIconUrl;
            y52Var.i = chat.baseRawIconUrl;
            y52Var.j = chat.lastMessageId;
            y52Var.k = chat.lastEventTime;
            y52Var.P = chat.joinTime;
            y52Var.l = chat.cid;
            y52Var.m = chat.newMessages;
            y52Var.l0 = chat.markedAsUnread;
            Protos.Chat.Chunk[] chunkArr = chat.chunk;
            if (chunkArr != null && chunkArr.length > 0) {
                for (Protos.Chat.Chunk chunk : chunkArr) {
                    y52Var.n.a(b.i(chunk), md4.REGULAR);
                }
            }
            Protos.Chat.Chunk[] chunkArr2 = chat.delayedChunk;
            if (chunkArr2 != null && chunkArr2.length > 0) {
                for (Protos.Chat.Chunk chunk2 : chunkArr2) {
                    y52Var.n.a(b.i(chunk2), md4.DELAYED);
                }
            }
            y52Var.o = chat.lastInput;
            Protos.Chat.ChatSettings chatSettings = chat.chatSettings;
            if (chatSettings != null) {
                e62 e62Var = new e62();
                e62Var.c = chatSettings.lastNotifMark;
                e62Var.d = chatSettings.lastNotifMessageId;
                e62Var.a = chatSettings.dontDisturbUntil;
                int[] iArr = chatSettings.options;
                if (iArr != null && iArr.length > 0) {
                    for (int i3 : iArr) {
                        if (i3 == 0) {
                            e62Var.a(c62.a);
                        } else if (i3 == 1) {
                            e62Var.a(c62.b);
                        } else if (i3 == 2) {
                            e62Var.a(c62.c);
                        }
                    }
                }
                e62Var.e = chatSettings.favoriteIndex;
                e62Var.f = chatSettings.hideMyLiveLocationPanelBeforeTime;
                e62Var.g = chatSettings.hideLiveLocationPanelBeforeTime;
                y52Var.p = new f62(e62Var);
            }
            Protos.Chat.ChatMedia chatMedia = chat.mediaAll;
            if (chatMedia != null) {
                y52Var.q = b.g(chatMedia);
            }
            Protos.Chat.ChatMedia chatMedia2 = chat.mediaPhotoVideo;
            if (chatMedia2 != null) {
                y52Var.r = b.g(chatMedia2);
            }
            Protos.Chat.ChatMedia chatMedia3 = chat.mediaMusic;
            if (chatMedia3 != null) {
                y52Var.t = b.g(chatMedia3);
            }
            Protos.Chat.ChatMedia chatMedia4 = chat.mediaAudio;
            if (chatMedia4 != null) {
                y52Var.u = b.g(chatMedia4);
            }
            Protos.Chat.ChatMedia chatMedia5 = chat.mediaFiles;
            if (chatMedia5 != null) {
                y52Var.v = b.g(chatMedia5);
            }
            Protos.Chat.ChatMedia chatMedia6 = chat.mediaLocations;
            if (chatMedia6 != null) {
                y52Var.w = b.g(chatMedia6);
            }
            Protos.Chat.ChatMedia chatMedia7 = chat.mediaShare;
            if (chatMedia7 != null) {
                y52Var.s = b.g(chatMedia7);
            }
            y52Var.x = chat.firstMessageId;
            Protos.Chat.Section[] sectionArr = chat.sections;
            if (sectionArr != null && sectionArr.length > 0) {
                for (Protos.Chat.Section section : sectionArr) {
                    w7 w7Var = new w7();
                    w7Var.c = section.id;
                    w7Var.d = section.title;
                    long[] jArr = section.stickers;
                    if (jArr != null) {
                        w7Var.e = ek8.m(jArr);
                    }
                    w7Var.a = section.marker;
                    w7Var.b = section.collapsed;
                    l62 l62Var = new l62(w7Var);
                    if (y52Var.y == null) {
                        y52Var.y = new ArrayList();
                    }
                    y52Var.y.add(l62Var);
                }
            }
            String[] strArr = chat.stickersOrder;
            if (strArr != null && strArr.length > 0) {
                y52Var.z = Arrays.asList(strArr);
            }
            y52Var.A = chat.stickersSyncTime;
            int[] iArr2 = chat.localChanges;
            if (iArr2 != null && iArr2.length > 0) {
                for (int i4 : iArr2) {
                    if (i4 == 0) {
                        y52Var.a(z52.a);
                    } else if (i4 == 1) {
                        y52Var.a(z52.b);
                    } else if (i4 == 2) {
                        y52Var.a(z52.c);
                    } else if (i4 == 3) {
                        y52Var.a(z52.o);
                    }
                }
            }
            Protos.Chat.ChatSubject chatSubject = chat.chatSubject;
            if (chatSubject != null) {
                long[] jArr2 = chatSubject.organizationIds;
                if (jArr2.length > 0) {
                    y52Var.D = new g62(jArr2);
                }
            }
            Protos.Chat.ChannelInfo channelInfo = chat.channelInfo;
            if (channelInfo != null) {
                chat.participantsCount = channelInfo.membersCount;
                chat.description = channelInfo.description;
                chat.admins = channelInfo.admins;
                if (channelInfo.signAdmin) {
                    Protos.Chat.ChatOptions chatOptions = new Protos.Chat.ChatOptions();
                    chatOptions.signAdmin = true;
                    chat.chatOptions = chatOptions;
                }
            }
            if (chat.participantsCount == 0 && y52Var.d().size() > 0) {
                chat.participantsCount = y52Var.d().size();
            }
            y52Var.G = chat.participantsCount;
            y52Var.H = chat.description;
            y52Var.I = ek8.m(chat.admins);
            long[] jArr3 = chat.admins;
            if (jArr3 == null || ((map = chat.adminParticipants) != null && jArr3.length <= map.size())) {
                y52Var.e(b.a(chat.adminParticipants));
            } else {
                HashMap map2 = new HashMap();
                Map<Long, Protos.Chat.AdminParticipant> map3 = chat.adminParticipants;
                if (map3 != null) {
                    map2.putAll(b.a(map3));
                }
                for (long j : chat.admins) {
                    if (!map2.containsKey(Long.valueOf(j))) {
                        Long lValueOf = Long.valueOf(j);
                        w52 w52Var = new w52();
                        w52Var.b = j;
                        w52Var.a = 2043;
                        map2.put(lValueOf, new x52(w52Var));
                    }
                }
                y52Var.e(map2);
            }
            y52Var.J = chat.blockedParticipantsCount;
            Protos.Chat.ChatOptions chatOptions2 = chat.chatOptions;
            if (chatOptions2 != null) {
                if (y52Var.K == null) {
                    y52Var.K = d62.j;
                }
                boolean z = y52Var.K.a;
                y52Var.K = new d62(chatOptions2.signAdmin, chatOptions2.onlyOwnerCanChangeIconTitle, chatOptions2.official, chatOptions2.onlyAdminCanAddMember, chatOptions2.allCanPinMessage, chatOptions2.onlyAdminCanCall, chatOptions2.sentByPhone, chatOptions2.serviceChat, chatOptions2.membersCanSeePrivateLink);
            }
            int i5 = chat.accessType;
            if (i5 == 0) {
                y52Var.r0 = 1;
            } else if (i5 == 1) {
                y52Var.r0 = 2;
            }
            y52Var.E = chat.link;
            y52Var.F = new ii5(chat.restrictions, 2);
            Protos.Chat.GroupChatInfo groupChatInfo = chat.groupChatInfo;
            if (groupChatInfo != null) {
                ad6 ad6Var = ad6.b;
                long j2 = groupChatInfo.groupId;
                boolean z2 = groupChatInfo.isAnswered;
                boolean z3 = groupChatInfo.isModerator;
                boolean z4 = groupChatInfo.isImportant;
                String str = groupChatInfo.name;
                String str2 = groupChatInfo.baseIconUrl;
                boolean z5 = groupChatInfo.isCustomTitle;
                boolean z6 = groupChatInfo.isMember;
                Protos.Chat.GroupChatInfo.GroupOptions groupOptions = groupChatInfo.groupOptions;
                if (groupOptions != null) {
                    ad6Var = new ad6(groupOptions.groupPremium);
                }
                ad6 ad6Var2 = ad6Var;
                int i6 = groupChatInfo.messagingPermissions;
                y52Var.C = new j62(j2, z2, z3, z4, str, str2, z5, z6, i6 != 1 ? i6 != 2 ? 1 : 3 : 2, ad6Var2);
            }
            y52Var.L = chat.pinnedMessageId;
            y52Var.M = chat.hidePinnedMessage;
            y52Var.N = chat.unreadReply;
            y52Var.O = chat.unreadPin;
            y52Var.Q = chat.messagesTtlSec;
            y52Var.S = chat.flagsSettings;
            Protos.Chat.VideoConversation videoConversation = chat.videoConversation;
            if (videoConversation != null) {
                long[] jArr4 = videoConversation.previewParticipantIds;
                if (jArr4 != null) {
                    arrayList2 = new ArrayList(jArr4.length);
                    for (long j3 : jArr4) {
                        arrayList2.add(Long.valueOf(j3));
                    }
                } else {
                    arrayList2 = null;
                }
                Protos.Chat.VideoConversation videoConversation2 = chat.videoConversation;
                int i7 = videoConversation2.type;
                int i8 = i7 != 1 ? i7 != 2 ? 1 : 3 : 2;
                n00 n00Var = new n00();
                n00Var.a = videoConversation2.conversationId;
                n00Var.b = videoConversation2.startedAt;
                n00Var.c = videoConversation2.joinLink;
                n00Var.d = videoConversation2.approxParticipantCount;
                n00Var.e = arrayList2;
                n00Var.f = i8;
                y52Var.T = new n00(n00Var);
            }
            y52Var.U = chat.lastOpenPositionTime;
            y52Var.V = chat.lastOpenPositionOffset;
            y52Var.W = chat.lastOpenReadMark;
            y52Var.X = (int) chat.lastOpenNewMessages;
            y52Var.Y = chat.lastSearchClickTime;
            y52Var.Z = chat.lastWriteTime;
            Protos.Chat.LastInputMedia[] lastInputMediaArr = chat.lastInputMedia;
            if (lastInputMediaArr != null) {
                ArrayList arrayList3 = new ArrayList(lastInputMediaArr.length);
                for (Protos.Chat.LastInputMedia lastInputMedia : lastInputMediaArr) {
                    f97 f97Var = new f97();
                    f97Var.a = lastInputMedia.originalId;
                    f97Var.b = lastInputMedia.originalUri;
                    f97Var.c = lastInputMedia.thumbnailUri;
                    f97Var.d = lastInputMedia.originalOrientation;
                    f97Var.e = lastInputMedia.originalDuration;
                    f97Var.f = lastInputMedia.mimeType;
                    f97Var.g = lastInputMedia.dateModified;
                    f97Var.h = lastInputMedia.editedUri;
                    f97Var.k = lastInputMedia.attachLocalId;
                    f97Var.i = lastInputMedia.type;
                    int[] iArr3 = lastInputMedia.wave;
                    if (iArr3 == null) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList();
                        for (int i9 : iArr3) {
                            arrayList.add(Integer.valueOf(i9));
                        }
                    }
                    f97Var.j = arrayList;
                    arrayList3.add(new g97(f97Var));
                }
                y52Var.a0 = arrayList3;
            }
            y52Var.b0 = chat.lastInputEditMessageId;
            y52Var.c0 = chat.lastInputReplyMessageId;
            y52Var.f0 = this.a.e(chat.draft);
            y52Var.g0 = chat.draftUpdateTime;
            y52Var.h0 = chat.draftUpdateTimeForSyncLogic;
            Protos.Chat.BotsInfo botsInfo = chat.botsInfo;
            y52Var.d0 = botsInfo == null ? kp0.c : new kp0(botsInfo.hasBots, botsInfo.suspendedBot);
            y52Var.e0 = chat.modified;
            y52Var.j0 = chat.liveLocationMessageIds;
            y52Var.i0 = chat.subscribedToUpdates;
            y52Var.k0 = chat.lastMentionMessageId;
            y52Var.n0 = chat.lastReactedMessageId;
            String str3 = chat.lastReaction;
            if (r1g.p(str3)) {
                y52Var.o0 = null;
            } else {
                y52Var.o0 = str3;
            }
            Protos.Chat.PushMessage pushMessage = chat.lastPushMessage;
            if (pushMessage != null) {
                y52Var.m0 = new k62(pushMessage.time, pushMessage.text, pushMessage.id);
            }
            y52Var.q0 = chat.lastFireDelayedErrorTime;
            y52Var.p0 = chat.lastDelayedUpdateTime;
            return new o62(y52Var);
        } catch (InvalidProtocolBufferNanoException e) {
            throw new ProtoException(e);
        }
    }
}
