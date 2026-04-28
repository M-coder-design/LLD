package org.example.Decorators;

import org.example.Interfaces.IProfileMatcher;

abstract public class ProfileMatcherDecorator implements IProfileMatcher {
    IProfileMatcher profileMatcher;
    public ProfileMatcherDecorator(IProfileMatcher profileMatcher)
    {
        this.profileMatcher = profileMatcher;
    }
}
