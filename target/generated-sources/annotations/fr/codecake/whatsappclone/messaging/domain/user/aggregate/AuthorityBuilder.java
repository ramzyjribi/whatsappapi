package fr.codecake.whatsappclone.messaging.domain.user.aggregate;

import fr.codecake.whatsappclone.messaging.domain.user.vo.AuthorityName;
import javax.annotation.processing.Generated;

@Generated("Jilt-1.5")
public class AuthorityBuilder {
  private AuthorityName name;

  public static AuthorityBuilder authority() {
    return new AuthorityBuilder();
  }

  public AuthorityBuilder name(AuthorityName name) {
    this.name = name;
    return this;
  }

  public Authority build() {
    return new Authority(name);
  }
}
