package cvut.reservation.system.security.model;

import cvut.reservation.system.model.Customer;
import cvut.reservation.system.model.Person;
import cvut.reservation.system.model.RoomManager;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.*;

public class UserDetails implements org.springframework.security.core.userdetails.UserDetails {

    private Person user;



    private final Set<GrantedAuthority> authoririties;

    public UserDetails(Person user) {
        Objects.requireNonNull(user);
        this.user = user;
        this.authoririties = new HashSet<>();
        addUserRole();
    }


    public UserDetails(Person user, Collection<GrantedAuthority> authorities) {
        Objects.requireNonNull(user);
        Objects.requireNonNull(authorities);
        this.user = user;
        this.authoririties = new HashSet<>();
        addUserRole();
        this.authoririties.addAll(authorities);
    }


    private void addUserRole() {
        authoririties.add(new SimpleGrantedAuthority(user.getPosition().toString()));
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.unmodifiableCollection(authoririties);
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return false;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public void eraseCredentials() {
        user.erasePassword();
    }

    public Person getUser() {
        return user;
    }
}
